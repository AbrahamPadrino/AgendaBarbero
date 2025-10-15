package com.example.agendabarbero

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.room.Room
import com.example.agendabarbero.navigation.NavManager
import com.example.agendabarbero.room.CitasDatabase
import com.example.agendabarbero.ui.theme.AgendaBarberoTheme
import com.example.agendabarbero.viewmodels.CitasViewModel

class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgendaBarberoTheme {
                Surface (modifier = Modifier.fillMaxSize()) {
                    // Instancia de DB y DAO
                    val database = Room.databaseBuilder(
                        this,
                        CitasDatabase::class.java,
                        "citas_database"
                    )
                        .fallbackToDestructiveMigration(false) //.fallbackToDestructiveMigration()
                        .build()
                    val dao = database.citasDao()
                    //
                    // Instancia de ViewModel
                    val viewModel = CitasViewModel(dao)
                    //
                    // Navegación
                    NavManager(viewModel = viewModel)


                }
            }
        }
    }
}
