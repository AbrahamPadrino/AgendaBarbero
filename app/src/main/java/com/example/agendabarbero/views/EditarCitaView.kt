package com.example.agendabarbero.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.agendabarbero.models.Cita
import com.example.agendabarbero.viewmodels.CitasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarCitaView(
    navController: NavController,
    viewModel: CitasViewModel,
    idCita: String,
    nombreCliente: String,
    telefonoCliente: String,
    correoCliente: String,
    servicioCita: String,
    diaCita: String,
    horaCita: String
){
    // Definir el lienzo
    Scaffold(
        // Barra superior
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Editar Cita",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack()}
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Regresar",
                            tint = Color.White
                        )
                    }
                }
            )
        }

        // Contenido
    ) {ContentEditarCitaView(
        it = it,
        navController = navController,
        viewModel = viewModel,
        idCita = idCita,
        nombreCliente = nombreCliente,
        telefonoCliente = telefonoCliente,
        correoCliente = correoCliente,
        servicioCita = servicioCita,
        diaCita = diaCita,
        horaCita = horaCita
    )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContentEditarCitaView(
    it: PaddingValues,
    navController: NavController,
    viewModel: CitasViewModel,
    idCita: String,
    nombreCliente: String,
    telefonoCliente: String,
    correoCliente: String,
    servicioCita: String,
    diaCita: String,
    horaCita: String
) {

    var nomCliente by rememberSaveable { mutableStateOf(nombreCliente) }
    var telCliente by rememberSaveable { mutableStateOf(telefonoCliente) }
    var emailCliente by remember { mutableStateOf(correoCliente) }

    val serviciosLista = listOf(
        "Selecciona un servicio",
        "Corte de Cabello  -- 8$",
        "Corte de Barba  -- 6$",
        "Definición de Cejas  -- 6$",
        "Peinado Especial  -- 4$",
        "Tinte y Coloración  -- 12$",
        "Tratamiento Facial  -- 10$",
        "Tratamiento Capilar  -- 14$"
    )
    var showServicios by remember { mutableStateOf(false) }
    var servicioSeleccionado by remember { mutableStateOf(servicioCita) }

    val diasLista = listOf("Seleccionar un dia", "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo")
    var showDias by rememberSaveable { mutableStateOf(false) }
    var diaSeleccionado by rememberSaveable { mutableStateOf(diaCita) }

    val horasLista = listOf(
        "Selecciona una hora",
        "9:00 a 10:00",
        "10:00 a 11:00",
        "11:00 a 12:00",
        "12:00 a 13:00",
        "13:00 a 14:00",
        "14:00 a 15:00",
        "15:00 a 16:00",
        "16:00 a 17:00",
        "17:00 a 18:00",
        "18:00 a 19:00",
        "19:00 a 20:00"
    )
    var showHoras by remember { mutableStateOf(false) }
    var horaSeleccionado by remember { mutableStateOf(horaCita) }

    val maxTel = 10

    Column(
        modifier = Modifier
            .padding(it)
            .padding(top = 30.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Campo de nombre
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
                .padding(bottom = 15.dp),
            value = nomCliente,
            onValueChange = {
                nomCliente = it
            },
            label = {
                Text(text = "Nombre del Cliente")
            },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Text)
        )
        // Campo de teléfono
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
                .padding(bottom = 15.dp),
            value = telCliente,
            onValueChange = {
                telCliente = it
            },
            label = {
                Text(text = "Teléfono del Cliente")
            },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
        )
        // Campo de correo
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
                .padding(bottom = 15.dp),
            value = emailCliente,
            onValueChange = {
                emailCliente = it
            },
            label = {
                Text(text = "Correo del Cliente")
            },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next)
        )

        // Lista desplegable de Servicios, Días y Horas Disponibles
        // Campo de servicios
        ExposedDropdownMenuBox(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
                .padding(bottom = 15.dp),
            expanded = showServicios,
            onExpandedChange = {
                showServicios = !showServicios
            }
        ) {
            TextField(
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                value = servicioSeleccionado,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = showServicios)
                },
                colors = ExposedDropdownMenuDefaults.textFieldColors()
            )
            ExposedDropdownMenu(
                expanded = showServicios,
                onDismissRequest = {
                    showServicios = false
                }
            ) {
                serviciosLista.forEachIndexed { index, s ->
                    DropdownMenuItem(
                        text = {
                            Text(text = s)
                        },
                        onClick = {
                            if (s != serviciosLista[0]) {
                                servicioSeleccionado = s
                            }
                            showServicios = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding

                    )
                }
            }
        }

        // Campo de días
        ExposedDropdownMenuBox(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
                .padding(bottom = 15.dp),
            expanded = showDias,
            onExpandedChange = {
                showDias = !showDias
            }
        ) {

            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                value = diaSeleccionado,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = showDias)
                },
                colors = ExposedDropdownMenuDefaults.textFieldColors()
            )

            ExposedDropdownMenu(
                expanded = showDias,
                onDismissRequest = {
                    showDias = false
                }
            ) {
                diasLista.forEachIndexed { index, s ->
                    DropdownMenuItem(
                        text = {
                            Text(text = s)
                        },
                        onClick = {
                            if (s != diasLista[0]) {
                                diaSeleccionado = s
                            }
                            showDias = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }
        // Campo de horas
        ExposedDropdownMenuBox(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 30.dp)
                .padding(bottom = 15.dp),
            expanded = showHoras,
            onExpandedChange = {
                showHoras = !showHoras
            }
        ) {

            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                value = horaSeleccionado,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = showHoras)
                },
                colors = ExposedDropdownMenuDefaults.textFieldColors()
            )

            ExposedDropdownMenu(
                expanded = showHoras,
                onDismissRequest = {
                    showHoras = false
                }
            ) {
                horasLista.forEachIndexed { index, s ->
                    DropdownMenuItem(
                        text = {
                            Text(text = s)
                        },
                        onClick = {
                            if (s != horasLista[0]) {
                                horaSeleccionado = s
                            }
                            showHoras = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }
        // Botón de editar cita
        Button(
            onClick = {
                val cita = Cita(
                    idCita = idCita,
                    nombreCliente = nomCliente,
                    telefonoCliente = telCliente,
                    correoCliente = emailCliente,
                    servicioCita = servicioSeleccionado,
                    diaCita = diaSeleccionado,
                    horaCita = horaSeleccionado
                )

                viewModel.actualizarCita(cita)
                navController.popBackStack()
            }

        ) {
            Text(text = "Actualizar Cita")
        }

    }
}
