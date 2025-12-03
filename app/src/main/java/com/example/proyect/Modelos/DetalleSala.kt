package com.example.proyect.Modelos


data class DetalleSala(
    val id: Int,
    val titulo: String,
    val imagenUrl: String?,
    val secciones: List<Seccion>
)

data class Seccion(
    val categoria: String,
    val items: List<String>
)