package com.example.mistareas.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.mistareas.data.Tarea
import com.example.mistareas.ui.components.TareaCard
import com.example.mistareas.ui.viewmodel.TareaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaScreen(
    viewModel: TareaViewModel,
    onNueva: () -> Unit,
    onEditar: (Int) -> Unit
) {
    val tareas by viewModel.tareas.collectAsState()
    var porEliminar by remember { mutableStateOf<Tarea?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Mis tareas") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onNueva) {
                Icon(Icons.Default.Add, contentDescription = "Nueva tarea")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        if (tareas.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay tareas. Toca + para agregar una.")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(tareas, key = { it.id }) { tarea ->
                    TareaCard(
                        tarea = tarea,
                        onClick = { onEditar(tarea.id) },
                        onEliminar = { porEliminar = tarea }
                    )
                }
            }
        }
    }

    porEliminar?.let { tarea ->
        AlertDialog(
            onDismissRequest = { porEliminar = null },
            title = { Text("Eliminar tarea") },
            text = { Text("¿Seguro que quieres eliminar \"${tarea.titulo}\"?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.eliminar(tarea)
                    porEliminar = null
                    scope.launch { snackbarHostState.showSnackbar("Tarea eliminada") }
                }) { Text("Eliminar") }
            },
            dismissButton = {
                TextButton(onClick = { porEliminar = null }) { Text("Cancelar") }
            }
        )
    }
}