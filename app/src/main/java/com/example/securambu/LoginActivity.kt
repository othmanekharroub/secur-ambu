package com.example.securambu

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.securambu.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {

        // Bouton Patient
        binding.btnPatient.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty()) {
                binding.tilEmail.error = "Veuillez entrer votre email"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                binding.tilPassword.error = "Veuillez entrer votre mot de passe"
                return@setOnClickListener
            }

            binding.tilEmail.error = null
            binding.tilPassword.error = null
            Toast.makeText(this, "Connexion Patient...", Toast.LENGTH_SHORT).show()
            goToMain()
        }

        // Bouton Chauffeur
        binding.btnChauffeur.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty()) {
                binding.tilEmail.error = "Veuillez entrer votre email"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                binding.tilPassword.error = "Veuillez entrer votre mot de passe"
                return@setOnClickListener
            }

            binding.tilEmail.error = null
            binding.tilPassword.error = null
            Toast.makeText(this, "Connexion Chauffeur...", Toast.LENGTH_SHORT).show()
            goToChauffeur()
        }

        // Bouton Google OAuth
        binding.btnGoogleLogin.setOnClickListener {
            Toast.makeText(this, "Connexion Google OAuth 2.0...", Toast.LENGTH_SHORT).show()
            goToMain()
        }
    }

    private fun goToMain() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    private fun goToChauffeur() {
        val intent = Intent(this, ChauffeurActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}