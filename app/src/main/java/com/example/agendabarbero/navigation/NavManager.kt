package com.example.agendabarbero.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.agendabarbero.viewmodels.CitasViewModel
import com.example.agendabarbero.views.AgregarCitaView
import com.example.agendabarbero.views.EditarCitaView
import com.example.agendabarbero.views.InicioView

@Composable
fun NavManager(
    viewModel: CitasViewModel
) {
    // Rutas de Navegación

    val navController = rememberNavController() // Recuerda las vistas
    // Navegación
    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {
        composable("inicio") {
            InicioView(navController, viewModel)
        }
        composable("agregar") {
            AgregarCitaView(navController, viewModel)
        }
        composable("editar/{idCita}/{nombreCliente}/{telefonoCliente}/{correoCliente}/{servicioCita}/{fechaCita}/{horaCita}",
            arguments = listOf(
                navArgument("idCita") { type = NavType.StringType },
                navArgument("nombreCliente") { type = NavType.StringType },
                navArgument("telefonoCliente") { type = NavType.StringType },
                navArgument("correoCliente") { type = NavType.StringType },
                navArgument("servicioCita") { type = NavType.StringType },
                navArgument("fechaCita") { type = NavType.StringType },
                navArgument("horaCita") { type = NavType.StringType },
            )
            ) {
            EditarCitaView(
                navController = navController,
                viewModel = viewModel,
                idCita = it.arguments?.getString("idCita") !!,
                nombreCliente = it.arguments?.getString("nombreCliente") !!,
                telefonoCliente = it.arguments?.getString("telefonoCliente") !!,
                correoCliente = it.arguments?.getString("correoCliente") !!,
                servicioCita = it.arguments?.getString("servicioCita") !!,
                diaCita = it.arguments?.getString("fechaCita") !!,
                horaCita = it.arguments?.getString("horaCita") !!
            )
        }
    }
}