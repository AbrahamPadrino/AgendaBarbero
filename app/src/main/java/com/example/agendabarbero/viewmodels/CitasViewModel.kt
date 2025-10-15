package com.example.agendabarbero.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.agendabarbero.models.Cita
import com.example.agendabarbero.room.CitasDatabaseDao
import com.example.agendabarbero.states.CitaState
import kotlinx.coroutines.launch

class CitasViewModel(
    private val dao: CitasDatabaseDao // Consumimos el DAO
): ViewModel() {
    var state by mutableStateOf(CitaState())
    private set // Indicador de que es de lectura y escritura dentro de la clase

    // Punto de partida cuando se crea la instancia de la clase
    init {
        viewModelScope.launch {
            dao.obtenerCitas().collect {
                state = state.copy(listaCitas = it)
            }
        }
    }
    fun agregarCita(cita: Cita) = viewModelScope.launch {
        dao.agregarCita(cita = cita)
    }

    fun actualizarCita(cita: Cita) = viewModelScope.launch {
        dao.actualizarCita(cita = cita)
    }

    fun borrarCita(cita: Cita) = viewModelScope.launch {
        dao.borrarCita(cita = cita)
    }
}