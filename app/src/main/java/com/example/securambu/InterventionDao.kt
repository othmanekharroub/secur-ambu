package com.example.securambu

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface InterventionDao {

    @Query("SELECT * FROM interventions ORDER BY id DESC")
    fun getAllInterventions(): LiveData<List<Intervention>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIntervention(intervention: Intervention)

    @Delete
    suspend fun deleteIntervention(intervention: Intervention)

    @Query("DELETE FROM interventions")
    suspend fun deleteAll()
}