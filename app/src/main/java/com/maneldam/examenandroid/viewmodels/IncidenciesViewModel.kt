package com.maneldam.examenandroid.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.maneldam.examenandroid.models.IncidenciesDatabase
import com.maneldam.examenandroid.models.IncidenciesEntity
import com.maneldam.examenandroid.models.IncidenciesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class IncidenciesViewModel(application: Application): AndroidViewModel(application) {


    private val repo: IncidenciesRepository

    init {
        val dao = IncidenciesDatabase.getDatabase(application).incidenciesDao()
        repo = IncidenciesRepository(dao)

    }

    fun addIncidencies(incidencies: IncidenciesEntity){
        viewModelScope.launch{
            repo.addIncidencia(incidencies)
        }
    }

}