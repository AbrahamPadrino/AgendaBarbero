package com.example.agendabarbero.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.agendabarbero.models.Cita

@Database(
    entities = [Cita::class],
    version = 2, // Version de la base de datos
    exportSchema = false
)

abstract class  CitasDatabase: RoomDatabase() {
    abstract fun citasDao(): CitasDatabaseDao
}