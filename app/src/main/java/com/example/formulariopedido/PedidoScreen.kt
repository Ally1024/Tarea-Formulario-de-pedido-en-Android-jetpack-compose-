package com.example.formulariopedido

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun PedidoScreen() {
    var uiState by remember { mutableStateOf(PedidoUiState()) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Formulario de Pedido",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = uiState.nombre,
                onValueChange = {
                    uiState = uiState.copy(nombre = it, mensajeEstado = "")
                },
                label = { Text("Nombre del cliente") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.nombreError.isNotEmpty()
            )
            if (uiState.nombreError.isNotEmpty()) {
                Text(
                    text = uiState.nombreError,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = uiState.telefono,
                onValueChange = {
                    uiState = uiState.copy(telefono = it, mensajeEstado = "")
                },
                label = { Text("Teléfono") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.telefonoError.isNotEmpty(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            if (uiState.telefonoError.isNotEmpty()) {
                Text(
                    text = uiState.telefonoError,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = uiState.direccion,
                onValueChange = {
                    uiState = uiState.copy(direccion = it, mensajeEstado = "")
                },
                label = { Text("Dirección") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.direccionError.isNotEmpty()
            )
            if (uiState.direccionError.isNotEmpty()) {
                Text(
                    text = uiState.direccionError,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = uiState.producto,
                onValueChange = {
                    uiState = uiState.copy(producto = it, mensajeEstado = "")
                },
                label = { Text("Producto") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.productoError.isNotEmpty()
            )
            if (uiState.productoError.isNotEmpty()) {
                Text(
                    text = uiState.productoError,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = uiState.cantidad,
                onValueChange = {
                    uiState = uiState.copy(cantidad = it, mensajeEstado = "")
                },
                label = { Text("Cantidad") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.cantidadError.isNotEmpty(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            if (uiState.cantidadError.isNotEmpty()) {
                Text(
                    text = uiState.cantidadError,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = uiState.notas,
                onValueChange = {
                    uiState = uiState.copy(notas = it, mensajeEstado = "")
                },
                label = { Text("Notas adicionales (opcional)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (!uiState.formularioValido) {
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                "No se puede enviar el formulario porque está incompleto"
                            )
                        }
                    } else {
                        uiState = uiState.copy(
                            cargando = true,
                            mensajeEstado = "Enviando pedido..."
                        )

                        scope.launch {
                            delay(2000)

                            uiState = PedidoUiState(
                                mensajeEstado = "Pedido enviado correctamente"
                            )
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.cargando
            ) {
                Text("Enviar")
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (uiState.cargando) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(10.dp))
            }

            if (uiState.mensajeEstado.isNotEmpty()) {
                Text(
                    text = uiState.mensajeEstado,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}