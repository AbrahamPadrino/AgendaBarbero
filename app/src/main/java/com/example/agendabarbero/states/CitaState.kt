package com.example.agendabarbero.states

import com.example.agendabarbero.models.Cita

data class CitaState(
    var listaCitas: List<Cita> = emptyList()
)
