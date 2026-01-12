package com.maneldam.examenandroid.models

import androidx.lifecycle.LiveData

class IncidenciesRepository (private val incidenciesDao: IncidenciesDao) {
    val allIncidencies: LiveData<List<IncidenciesEntity>> = incidenciesDao.readIncidents()


    suspend fun addIncidencia(incidenciaEntity: IncidenciesEntity){
        incidenciesDao.addIncident(incidenciaEntity)
    }
}