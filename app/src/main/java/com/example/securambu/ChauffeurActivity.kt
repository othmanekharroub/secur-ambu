package com.example.securambu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.securambu.databinding.ActivityChauffeurBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.messaging.FirebaseMessaging

class ChauffeurActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChauffeurBinding
    private lateinit var adapter: DemandeAdapter
    private var isDisponible = true
    private val demandes = mutableListOf<Demande>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChauffeurBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupStatut()
        getFCMToken()
        listenForDemandes()
    }

    private fun listenForDemandes() {
        val database = FirebaseDatabase.getInstance()
        val ref = database.getReference("demandes")

        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                demandes.clear()
                for (child in snapshot.children) {
                    val statut = child.child("statut").getValue(String::class.java)
                    if (statut == "en_attente") {
                        val patient = child.child("patient").getValue(String::class.java) ?: "Patient"
                        val distance = child.child("distance").getValue(String::class.java) ?: "N/A"
                        demandes.add(Demande(child.key ?: "", patient, distance, true))
                    }
                }
                adapter.notifyDataSetChanged()

                if (demandes.isNotEmpty()) {
                    Toast.makeText(
                        this@ChauffeurActivity,
                        "🚨 Nouvelle demande reçue!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }

    private fun setupRecyclerView() {
        adapter = DemandeAdapter(
            demandes,
            onAccepter = { demande ->
                // Mettre à jour le statut dans Firebase
                FirebaseDatabase.getInstance()
                    .getReference("demandes")
                    .child(demande.id)
                    .child("statut")
                    .setValue("acceptee")
                Toast.makeText(this, "✅ Demande de ${demande.nomPatient} acceptée!", Toast.LENGTH_SHORT).show()
                adapter.removeDemande(demande)
            },
            onRefuser = { demande ->
                // Supprimer de Firebase
                FirebaseDatabase.getInstance()
                    .getReference("demandes")
                    .child(demande.id)
                    .removeValue()
                Toast.makeText(this, "❌ Demande de ${demande.nomPatient} refusée", Toast.LENGTH_SHORT).show()
                adapter.removeDemande(demande)
            }
        )
        binding.recyclerDemandes.layoutManager = LinearLayoutManager(this)
        binding.recyclerDemandes.adapter = adapter
    }

    private fun setupStatut() {
        binding.btnStatut.setOnClickListener {
            isDisponible = !isDisponible
            if (isDisponible) {
                binding.btnStatut.text = "Je suis Disponible"
                binding.btnStatut.backgroundTintList =
                    android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#4CAF50"))
                binding.tvStatut.text = "🟢 Disponible"
            } else {
                binding.btnStatut.text = "Je suis Occupé"
                binding.btnStatut.backgroundTintList =
                    android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#D32F2F"))
                binding.tvStatut.text = "🔴 Occupé"
            }
        }
    }

    private fun getFCMToken() {
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result
                getSharedPreferences("fcm_prefs", MODE_PRIVATE)
                    .edit()
                    .putString("fcm_token", token)
                    .apply()
            }
        }
    }
}