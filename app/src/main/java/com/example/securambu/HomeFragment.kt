package com.example.securambu

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.securambu.databinding.FragmentHomeBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class HomeFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var mMap: GoogleMap
    private lateinit var viewModel: AmbulanceViewModel

    private val CHAUFFEUR_TOKEN = "c_UrHdTQTGKt8yzT4AE_A8:APA91bFXHGZVmwcxaolQ8yjbE1WCE0mP0y2cf7WrgT9I3jMqD6dWNapmiZjaiheJDhxfDma1cRBjacqjgeZUzXQrI7XIX5UssUoTubCo2m5bI_xdHPXDHps"
    private val SERVER_KEY = "YOUR_SERVER_KEY"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Valeurs par défaut
        binding.tvTempsArrivee.text = "4 min"
        binding.tvDistance.text = "1.2 km de vous"

        viewModel = ViewModelProvider(this)[AmbulanceViewModel::class.java]

        val mapFrag = childFragmentManager
            .findFragmentById(R.id.mapFragment) as SupportMapFragment
        mapFrag.getMapAsync(this)

        binding.btnDemanderAmbulance.setOnClickListener {
            val ambulances = viewModel.ambulances.value
            val nearest = ambulances?.firstOrNull { it.disponible }
            val distance = nearest?.distance ?: 1.2
            val temps = nearest?.tempsArrivee ?: 4

            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("🚑 Demande d'ambulance")
                .setMessage("Une ambulance est disponible à $distance km\nTemps d'arrivée estimé: $temps minutes")
                .setPositiveButton("Confirmer") { _, _ ->
                    // Envoyer la demande via Firebase
                    val database = com.google.firebase.database.FirebaseDatabase.getInstance()
                    val ref = database.getReference("demandes")
                    val demandeId = ref.push().key ?: return@setPositiveButton

                    val demande = mapOf(
                        "patient" to "Patient",
                        "distance" to "$distance km",
                        "temps" to "$temps min",
                        "statut" to "en_attente",
                        "timestamp" to System.currentTimeMillis()
                    )

                    ref.child(demandeId).setValue(demande)
                        .addOnSuccessListener {
                            Toast.makeText(requireContext(), "✅ Ambulance en route!", Toast.LENGTH_LONG).show()
                        }
                        .addOnFailureListener {
                            Toast.makeText(requireContext(), "❌ Erreur: ${it.message}", Toast.LENGTH_SHORT).show()
                        }
                }
                .setNegativeButton("Annuler", null)
                .show()
        }

        binding.btnContacter.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = android.net.Uri.parse("tel:15")
            startActivity(intent)
        }

        binding.btnHopitaux.setOnClickListener {
            (activity as MainActivity).loadFragment(CarteFragment())
        }

        binding.btnProfil.setOnClickListener {
            (activity as MainActivity).loadFragment(ProfilFragment())
        }

        binding.btnHistorique.setOnClickListener {
            (activity as MainActivity).loadFragment(HistoriqueFragment())
        }

        binding.featureDonnees.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("🔒 Données médicales protégées")
                .setMessage("Vos données médicales sont cryptées de bout en bout avec SSL/TLS.")
                .setPositiveButton("OK", null)
                .show()
        }

        binding.featureReseau.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("📶 Réseau sécurisé")
                .setMessage("Connexion sécurisée via SSL Pinning. Protection contre les attaques MITM garantie.")
                .setPositiveButton("OK", null)
                .show()
        }

        binding.featureIntervention.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("⚡ Intervention rapide")
                .setMessage("Nos équipes sont disponibles 24h/24 et 7j/7. Temps d'intervention moyen: 4 minutes.")
                .setPositiveButton("OK", null)
                .show()
        }

        binding.cardCarte.setOnClickListener {
            (activity as MainActivity).loadFragment(CarteFragment())
        }
    }

    private fun sendNotificationToChauffeur(distance: String, temps: String) {
        Thread {
            try {
                val url = java.net.URL("https://fcm.googleapis.com/fcm/send")
                val conn = url.openConnection() as java.net.HttpURLConnection
                conn.requestMethod = "POST"
                conn.setRequestProperty("Content-Type", "application/json")
                conn.setRequestProperty("Authorization", "key=$SERVER_KEY")
                conn.doOutput = true

                val body = """
                    {
                        "to": "$CHAUFFEUR_TOKEN",
                        "notification": {
                            "title": "🚨 Nouvelle demande d'ambulance!",
                            "body": "Patient à $distance km - Temps estimé: $temps min"
                        }
                    }
                """.trimIndent()

                conn.outputStream.write(body.toByteArray())
                conn.responseCode
                conn.disconnect()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        val casablanca = LatLng(33.5731, -7.5898)
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(casablanca, 13f))
        mMap.addMarker(MarkerOptions().position(casablanca).title("Votre position"))

        viewModel.fetchAmbulances(casablanca.latitude, casablanca.longitude)

        viewModel.ambulances.observe(viewLifecycleOwner) { ambulances ->
            ambulances.firstOrNull()?.let { nearest ->
                binding.tvTempsArrivee.text = "${nearest.tempsArrivee} min"
                binding.tvDistance.text = "${nearest.distance} km de vous"
            }
            ambulances.forEach { ambulance ->
                val pos = LatLng(ambulance.latitude, ambulance.longitude)
                mMap.addMarker(
                    MarkerOptions()
                        .position(pos)
                        .title("Ambulance ${ambulance.id}")
                        .snippet("${ambulance.distance} km - ${ambulance.tempsArrivee} min")
                        .icon(BitmapDescriptorFactory.defaultMarker(
                            if (ambulance.disponible) BitmapDescriptorFactory.HUE_RED
                            else BitmapDescriptorFactory.HUE_ORANGE
                        ))
                )
            }
        }

        mMap.setOnMapClickListener {
            (activity as MainActivity).loadFragment(CarteFragment())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}