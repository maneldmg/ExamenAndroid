package com.maneldam.examenandroid.models

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [IncidenciesEntity::class], version = 1, exportSchema = false)
abstract class IncidenciesDatabase : RoomDatabase() {


    abstract fun incidenciesDao(): IncidenciesDao


    companion object {
        @Volatile
        private var INSTANCE: IncidenciesDatabase? = null


        fun getDatabase(context: Context): IncidenciesDatabase{
            return INSTANCE ?: synchronized(this){

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    IncidenciesDatabase::class.java,
                    "db_incidents"
                )
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}