package com.example.mistareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mistareas.ui.screens.FormularioScreen
import com.example.mistareas.ui.screens.ListaScreen
import com.example.mistareas.ui.theme.MisTareasTheme
import com.example.mistareas.ui.viewmodel.TareaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MisTareasTheme {
                val navController = rememberNavController()
                val viewModel: TareaViewModel = viewModel()

                NavHost(navController = navController, startDestination = "lista") {
                    composable("lista") {
                        ListaScreen(
                            viewModel = viewModel,
                            onNueva = { navController.navigate("formulario/0") },
                            onEditar = { id -> navController.navigate("formulario/$id") }
                        )
                    }
                    composable(
                        route = "formulario/{id}",
                        arguments = listOf(navArgument("id") { type = NavType.IntType })
                    ) { entry ->
                        FormularioScreen(
                            viewModel = viewModel,
                            id = entry.arguments?.getInt("id") ?: 0,
                            onVolver = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}