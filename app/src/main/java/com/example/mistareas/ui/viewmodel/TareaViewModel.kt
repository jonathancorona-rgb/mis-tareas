package com.example.mistareas.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mistareas.data.AppDatabase
import com.example.mistareas.data.Tarea
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TareaViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.obtener(app).tareaDao()

    val tareas: StateFlow<List<Tarea>> = dao.obtenerTodas()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    suspend fun obtenerPorId(id: Int): Tarea? = dao.obtenerPorId(id)

    fun guardar(tarea: Tarea) {
        viewModelScope.launch {
            if (tarea.id == 0) dao.insertar(tarea) else dao.actualizar(tarea)
        }
    }

    fun eliminar(tarea: Tarea) {
        viewModelScope.launch { dao.eliminar(tarea) }
    }
}