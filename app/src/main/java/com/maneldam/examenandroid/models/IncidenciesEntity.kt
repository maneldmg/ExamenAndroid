package com.maneldam.examenandroid.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("incidents")
data class IncidenciesEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nomAlumn: String,
    val incident: String,
    val gravityLevel: String,

)
