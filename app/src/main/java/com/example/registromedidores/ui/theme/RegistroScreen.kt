package com.example.registromedidores.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.registromedidores.R

@Composable
fun RegistroScreen(
    onGuardar: (
        tipo: String,
        valor: Int,
        fecha: String
    ) -> Unit
) {
    val context = LocalContext.current

    val mensajeErrorValor = stringResource(R.string.error_valor)
    val mensajeErrorFecha = stringResource(R.string.error_fecha)

    var valorTexto by remember {
        mutableStateOf("")
    }

    var fecha by remember {
        mutableStateOf("")
    }

    var tipoSeleccionado by remember {
        mutableStateOf("AGUA")
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            text = stringResource(R.string.registro_medidor)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = valorTexto,
            onValueChange = { nuevoValor ->
                if (nuevoValor.all { it.isDigit() }) {
                    valorTexto = nuevoValor
                }
            },
            label = {
                Text(
                    text = stringResource(R.string.valor_medidor)
                )
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = fecha,
            onValueChange = {
                fecha = it
            },
            label = {
                Text(
                    text = stringResource(R.string.fecha)
                )
            },
            placeholder = {
                Text(
                    text = stringResource(R.string.formato_fecha)
                )
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.tipo_medidor)
        )

        OpcionMedidor(
            texto = stringResource(R.string.agua),
            seleccionado = tipoSeleccionado == "AGUA",
            onSeleccionar = {
                tipoSeleccionado = "AGUA"
            }
        )

        OpcionMedidor(
            texto = stringResource(R.string.luz),
            seleccionado = tipoSeleccionado == "LUZ",
            onSeleccionar = {
                tipoSeleccionado = "LUZ"
            }
        )

        OpcionMedidor(
            texto = stringResource(R.string.gas),
            seleccionado = tipoSeleccionado == "GAS",
            onSeleccionar = {
                tipoSeleccionado = "GAS"
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val valor = valorTexto.toIntOrNull()

                if (valor == null || valor <= 0) {
                    Toast.makeText(
                        context,
                        mensajeErrorValor,
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (fecha.isBlank()) {
                    Toast.makeText(
                        context,
                        mensajeErrorFecha,
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    onGuardar(
                        tipoSeleccionado,
                        valor,
                        fecha
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.guardar_medicion)
            )
        }
    }
}

@Composable
private fun OpcionMedidor(
    texto: String,
    seleccionado: Boolean,
    onSeleccionar: () -> Unit
) {
    Row {
        RadioButton(
            selected = seleccionado,
            onClick = onSeleccionar
        )

        Text(
            text = texto,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}