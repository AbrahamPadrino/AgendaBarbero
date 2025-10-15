package com.example.agendabarbero.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "citas")
data class Cita(
    @PrimaryKey(autoGenerate = false)
    val idCita: String,
    @ColumnInfo(name = "nombreCliente")
    var nombreCliente: String,
    @ColumnInfo(name = "telefonoCliente")
    var telefonoCliente: String,
    @ColumnInfo(name = "correoCliente")
    var correoCliente: String,
    @ColumnInfo(name = "servicioCita")
    var servicioCita: String,
    @ColumnInfo(name = "diaCita")
    var diaCita: String,
    @ColumnInfo(name = "horaCita")
    var horaCita: String

)
