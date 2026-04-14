package com.example.formulariopedido

data class PedidoUiState(
    val nombre: String = "",
    val telefono: String = "",
    val direccion: String = "",
    val producto: String = "",
    val cantidad: String = "",
    val notas: String = "",
    val cargando: Boolean = false,
    val mensajeEstado: String = ""
) {

    val nombreError: String
        get() = when {
            nombre.isEmpty() -> "El nombre es obligatorio"
            !nombre.all { it.isLetter() } -> "El nombre solo debe contener letras"
            nombre.length < 3 -> "El nombre debe tener al menos 3 caracteres"
            else -> ""
        }

    val telefonoError: String
        get() = when {
            telefono.isEmpty() -> "El teléfono es obligatorio"
            !telefono.all { it.isDigit() } -> "El teléfono solo debe contener números"
            telefono.length < 8 -> "El teléfono debe tener al menos 8 dígitos"
            else -> ""
        }

    val direccionError: String
        get() = when {
            direccion.isEmpty() -> "La dirección es obligatoria"
            else -> ""
        }

    val productoError: String
        get() = when {
            producto.isEmpty() -> "El producto es obligatorio"
            else -> ""
        }

    val cantidadError: String
        get() = when {
            cantidad.isEmpty() -> "La cantidad es obligatoria"
            cantidad.toIntOrNull() == null -> "La cantidad debe ser numérica"
            cantidad.toIntOrNull()!! <= 0 -> "La cantidad debe ser mayor que cero"
            else -> ""
        }

    val formularioValido: Boolean
        get() = nombreError.isEmpty() &&
                telefonoError.isEmpty() &&
                direccionError.isEmpty() &&
                productoError.isEmpty() &&
                cantidadError.isEmpty()
}