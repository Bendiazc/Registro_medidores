package com.example.registromedidores.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Medicion::class],
    version = 1,
    exportSchema = false
)
abstract class MedicionDatabase : RoomDatabase() {

    abstract fun medicionDao(): MedicionDao

    companion object {

        @Volatile
        private var INSTANCE: MedicionDatabase? = null

        fun obtenerDatabase(context: Context): MedicionDatabase {

            return INSTANCE ?: synchronized(this) {

                val instancia = Room.databaseBuilder(
                    context.applicationContext,
                    MedicionDatabase::class.java,
                    "mediciones_database"
                ).build()

                INSTANCE = instancia

                instancia
            }
        }
    }
}