package com.example.proyect.Modelos

data class Producto(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val imagenUrl: String,
    val precio: Double? = null
)
