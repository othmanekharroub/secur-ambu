package com.example.securambu

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.securambu.databinding.FragmentProfilBinding

class ProfilFragment : Fragment() {

    private var _binding: FragmentProfilBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireContext().getSharedPreferences("profil_prefs", Context.MODE_PRIVATE)

        // Charger les données sauvegardées
        binding.etNom.setText(prefs.getString("nom", ""))
        binding.etPrenom.setText(prefs.getString("prenom", ""))
        binding.etGroupeSanguin.setText(prefs.getString("groupe_sanguin", ""))
        binding.etTelephone.setText(prefs.getString("telephone", ""))
        binding.etAllergies.setText(prefs.getString("allergies", ""))


        // Sauvegarder profil + fiche
        binding.btnSauvegarder.setOnClickListener {
            val nom = binding.etNom.text.toString()
            val prenom = binding.etPrenom.text.toString()
            val groupeSanguin = binding.etGroupeSanguin.text.toString()
            val telephone = binding.etTelephone.text.toString()
            val allergies = binding.etAllergies.text.toString()

            // SharedPreferences
            prefs.edit()
                .putString("nom", nom)
                .putString("prenom", prenom)
                .putString("groupe_sanguin", groupeSanguin)
                .putString("telephone", telephone)
                .putString("allergies", allergies)
                .apply()

            // Stockage Interne - Fiche d'intervention
            val ficheContenu = """
                FICHE D'INTERVENTION - Secur'Ambu
                ================================
                Nom: $nom $prenom
                Téléphone: $telephone
                Groupe sanguin: $groupeSanguin
                Allergies: $allergies
                Date: ${java.util.Date()}
            """.trimIndent()

            val saved = FicheManager.saveFiche(requireContext(), ficheContenu)

            if (saved) {
                Toast.makeText(requireContext(), "✅ Profil et fiche sauvegardés!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Profil sauvegardé", Toast.LENGTH_SHORT).show()
            }
        }
        binding.btnPartager.setOnClickListener {
            val cursor = requireContext().contentResolver.query(
                FicheContentProvider.CONTENT_URI,
                null, null, null, null
            )
            cursor?.use {
                if (it.moveToFirst()) {
                    val contenu = it.getString(0)
                    androidx.appcompat.app.AlertDialog.Builder(requireContext())
                        .setTitle("📋 Fiche d'intervention")
                        .setMessage(contenu)
                        .setPositiveButton("OK", null)
                        .show()
                } else {
                    android.widget.Toast.makeText(
                        requireContext(),
                        "Aucune fiche trouvée - Sauvegardez d'abord!",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}