package com.example.registromedidores.data

import kotlinx.coroutines.flow.Flow

class MedicionRepository(
    private val medicionDao: MedicionDao
) {

    val mediciones: Flow<List<Medicion>> =
        medicionDao.obtenerMediciones()

    suspend fun insertar(medicion: Medicion) {
        medicionDao.insertar(medicion)
    }
}