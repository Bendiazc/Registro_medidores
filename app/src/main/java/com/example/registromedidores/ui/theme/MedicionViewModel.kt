package com.example.registromedidores.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.registromedidores.data.Medicion
import com.example.registromedidores.data.MedicionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MedicionViewModel(
    private val repository: MedicionRepository
) : ViewModel() {

    val mediciones: StateFlow<List<Medicion>> =
        repository.mediciones.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun guardarMedicion(
        tipo: String,
        valor: Int,
        fecha: String,
        alFinalizar: () -> Unit
    ) {
        viewModelScope.launch {

            val nuevaMedicion = Medicion(
                tipo = tipo,
                valor = valor,
                fecha = fecha
            )

            repository.insertar(nuevaMedicion)

            alFinalizar()
        }
    }
}