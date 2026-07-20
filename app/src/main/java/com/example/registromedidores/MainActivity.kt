package com.example.registromedidores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.registromedidores.data.MedicionDatabase
import com.example.registromedidores.data.MedicionRepository
import com.example.registromedidores.ui.ListaScreen
import com.example.registromedidores.ui.MedicionViewModel
import com.example.registromedidores.ui.MedicionViewModelFactory
import com.example.registromedidores.ui.RegistroScreen
import com.example.registromedidores.ui.theme.RegistroMedidoresTheme

class MainActivity : ComponentActivity() {

    private val database by lazy {
        MedicionDatabase.obtenerDatabase(applicationContext)
    }

    private val repository by lazy {
        MedicionRepository(database.medicionDao())
    }

    private val viewModel: MedicionViewModel by viewModels {
        MedicionViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RegistroMedidoresTheme {

                val navController = rememberNavController()

                val mediciones by viewModel.mediciones
                    .collectAsStateWithLifecycle()

                NavHost(
                    navController = navController,
                    startDestination = "lista"
                ) {

                    composable("lista") {
                        ListaScreen(
                            mediciones = mediciones,
                            onNuevaMedicion = {
                                navController.navigate("registro")
                            }
                        )
                    }

                    composable("registro") {
                        RegistroScreen(
                            onGuardar = { tipo, valor, fecha ->

                                viewModel.guardarMedicion(
                                    tipo = tipo,
                                    valor = valor,
                                    fecha = fecha,
                                    alFinalizar = {
                                        navController.popBackStack()
                                    }
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}