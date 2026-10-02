package com.example.securambu

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "interventions")
data class Intervention(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val date: String,
    val heure: String,
    val adresse: String,
    val statut: String,
    val distance: String,
    val duree: String
)