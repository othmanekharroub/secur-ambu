package com.example.securambu

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface AmbulanceApi {

    @GET("ambulances/nearby")
    suspend fun getAmbulancesNearby(
        @Query("lat") latitude: Double,
        @Query("lng") longitude: Double,
        @Query("radius") radius: Int = 5000
    ): Response<AmbulanceResponse>
}