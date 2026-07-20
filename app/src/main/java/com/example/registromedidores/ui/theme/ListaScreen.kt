package com.example.registromedidores.ui

import androidx.compose.ui.res.stringResource
import com.example.registromedidores.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.registromedidores.data.Medicion

@Composable
fun ListaScreen(
    mediciones: List<Medicion>,
    onNuevaMedicion: () -> Unit
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onNuevaMedicion) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.agregar_medicion)
                )
            }
        }
    ) { padding ->

        if (mediciones.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.sin_mediciones))
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                items(mediciones) { medicion ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = when (medicion.tipo) {
                                "AGUA" -> Icons.Default.WaterDrop
                                "LUZ" -> Icons.Default.Bolt
                                "GAS" -> Icons.Default.LocalFireDepartment
                                else -> Icons.Default.WaterDrop
                            },
                            contentDescription = medicion.tipo
                        )

                        Text(
                            text = when (medicion.tipo) {
                                "AGUA" -> stringResource(R.string.agua)
                                "LUZ" -> stringResource(R.string.luz)
                                "GAS" -> stringResource(R.string.gas)
                                else -> medicion.tipo
                            },
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 16.dp)
                        )

                        Text(
                            text = medicion.valor.toString(),
                            modifier = Modifier.weight(1f)
                        )

                        Text(medicion.fecha)
                    }

                    HorizontalDivider()
                }
            }
        }
    }
}