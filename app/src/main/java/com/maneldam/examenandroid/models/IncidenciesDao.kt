package com.maneldam.examenandroid.models

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface IncidenciesDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addIncident(incident: IncidenciesEntity)

    @Query("SELECT * FROM incidents")
    fun readIncidents(): LiveData<List<IncidenciesEntity>>

    @Query("SELECT * FROM incidents WHERE nomAlumn = :nom")
    fun filterByNom(nom: String): LiveData<List<IncidenciesEntity>>
}