package com.example.securambu


import android.content.Context
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

object FicheManager {

    private const val FICHE_FILENAME = "fiche_intervention.txt"

    // Sauvegarder la fiche d'intervention
    fun saveFiche(context: Context, contenu: String): Boolean {
        return try {
            val file = File(context.filesDir, FICHE_FILENAME)
            FileOutputStream(file).use { it.write(contenu.toByteArray()) }
            true
        } catch (e: Exception) {
            false
        }
    }

    // Lire la fiche d'intervention
    fun readFiche(context: Context): String {
        return try {
            val file = File(context.filesDir, FICHE_FILENAME)
            if (!file.exists()) return ""
            FileInputStream(file).use { it.readBytes().toString(Charsets.UTF_8) }
        } catch (e: Exception) {
            ""
        }
    }

    // Vérifier si la fiche existe
    fun ficheExists(context: Context): Boolean {
        return File(context.filesDir, FICHE_FILENAME).exists()
    }
}