package com.maneldam.examenandroid.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.maneldam.examenandroid.models.IncidenciesDatabase
import com.maneldam.examenandroid.models.IncidenciesEntity
import com.maneldam.examenandroid.models.IncidenciesRepository

class LlistatViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: IncidenciesRepository

    val incidencies: LiveData<List<IncidenciesEntity>>
    init{
        val dao = IncidenciesDatabase
            .getDatabase(application)
            .incidenciesDao()

            repository = IncidenciesRepository(dao)
            incidencies = repository.allIncidencies
    }
}