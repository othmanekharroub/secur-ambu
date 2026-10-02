package com.example.securambu

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AmbulanceRepository {

    private val api = NetworkClient.retrofit.create(AmbulanceApi::class.java)

    suspend fun getAmbulancesNearby(lat: Double, lng: Double): List<AmbulanceData> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getAmbulancesNearby(lat, lng)
                if (response.isSuccessful) {
                    response.body()?.ambulances ?: emptyList()
                } else {
                    // Données simulées si pas de serveur
                    getSimulatedAmbulances(lat, lng)
                }
            } catch (e: Exception) {
                // Données simulées en cas d'erreur réseau
                getSimulatedAmbulances(lat, lng)
            }
        }
    }

    private fun getSimulatedAmbulances(lat: Double, lng: Double): List<AmbulanceData> {
        return listOf(
            AmbulanceData("AMB001", lat + 0.007, lng + 0.005, 1.2, true, 4),
            AmbulanceData("AMB002", lat - 0.006, lng + 0.008, 2.1, true, 7),
            AmbulanceData("AMB003", lat + 0.005, lng - 0.009, 3.5, false, 12)
        )
    }
}