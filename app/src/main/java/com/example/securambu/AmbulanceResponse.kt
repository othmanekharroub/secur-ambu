package com.example.securambu

data class AmbulanceResponse(
    val status: String,
    val ambulances: List<AmbulanceData>
)

data class AmbulanceData(
    val id: String,
    val latitude: Double,
    val longitude: Double,
    val distance: Double,
    val disponible: Boolean,
    val tempsArrivee: Int
)