package com.example.agendabarbero.views

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.agendabarbero.models.Cita
import com.example.agendabarbero.viewmodels.CitasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InicioView(
    navController: NavController,
    viewModel: CitasViewModel
) {
    Scaffold(
        // Barra superior
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        modifier = Modifier.padding(start = 16.dp),
                        text = "Agenda Barbero",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                },

                navigationIcon = {
                    Icon(
                        modifier = Modifier.padding(start = 16.dp),
                        imageVector = Icons.Default.List,
                        contentDescription = "Buscar",
                        tint = Color.White
                    )

                },

                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )

            )
        },
        // Botón flotante
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("agregar")
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar cita"
                )
            }
        }

        // Contenido
    ) {
        InicioContentView(
            it = it,
            navController = navController,
            viewModel = viewModel
        )
    }
}

@Composable
fun InicioContentView(
    it: PaddingValues,
    navController: NavController,
    viewModel: CitasViewModel
) {
    val txtCliente = rememberSaveable { mutableStateOf("") }
    val state = viewModel.state

    Column(
        modifier = Modifier
            .padding(it)
    ) {
        // Campo de búsqueda
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Campo de búsqueda
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth(),
                value = txtCliente.value,
                onValueChange = {
                    txtCliente.value = it
                },
                placeholder = {
                    Text(text = "Nombre del Cliente")
                },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar"
                    )
                },
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
        }
        // Convierte los días de la semana en un mapa para acceder a ellos por nombre
        val diasOrden = mapOf(
            "Lunes" to 1,
            "Martes" to 2,
            "Miercoles" to 3,
            "Jueves" to 4,
            "Viernes" to 5,
            "Sabado" to 6,
            "Domingo" to 7
        )
        // Lista de citas
        LazyColumn {
            items(
                state.listaCitas
                    .filter {
                        it.nombreCliente.lowercase().contains(txtCliente.value.lowercase())
                    }
                    .sortedWith(    // Ordenamiento Compuesto
                        compareBy<Cita> { diasOrden[it.diaCita] ?: Int.MAX_VALUE }   // Primero por día
                            .thenBy { parseHora(it.horaCita) }              // luego por hora inicial como número
                        /*
                        * .thenBy { } asegura que si hay varias citas en el mismo día,
                        * se ordenen de menor a mayor por hora.
                        * */
                    )
            ) { cita ->
                // Tarjeta de cita
                Card(
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.align(Alignment.TopStart)
                        ) {
                            Text(
                                text = cita.nombreCliente,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = cita.telefonoCliente,
                            )
                            Text(
                                text = cita.diaCita,
                            )
                            Text(
                                text = cita.horaCita,
                            )
                            Text(
                                text = cita.servicioCita,
                            )
                        }

                        Row(
                            modifier = Modifier.align(Alignment.TopEnd),
                            horizontalArrangement = Arrangement.End
                        ) {
                            IconButton(
                                onClick = {
                                    navController.navigate(
                                        "editar/${cita.idCita}/${cita.nombreCliente}/${cita.telefonoCliente}/${cita.correoCliente}/${cita.servicioCita}/${cita.diaCita}/${cita.horaCita}"
                                    )
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "editar"
                                )
                            }

                            IconButton(
                                onClick = {
                                    viewModel.borrarCita(cita)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "borrar"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/* Función auxiliar para convertir "9:00 a 10:00" → 9, "14:00 a 15:00" → 14 */
fun parseHora(horaCita: String): Int {
    // Tomamos la primera parte antes del ":"
    return horaCita.substringBefore(":").toIntOrNull() ?: 0
}