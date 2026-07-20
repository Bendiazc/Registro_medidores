package com.example.registromedidores.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicionDao {

    @Insert
    suspend fun insertar(medicion: Medicion)

    @Query("SELECT * FROM mediciones ORDER BY id DESC")
    fun obtenerMediciones(): Flow<List<Medicion>>
}