package com.example.proyect.Modelos

data class ReservaResponse(
    val success: Boolean,
    val data: List<Reserva> = emptyList(),
    val message: String? = null
)