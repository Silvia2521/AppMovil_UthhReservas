package com.example.proyect.Modelos

data class RespuestaLogin(

    val success: Boolean,
    val nombre: String,
    val rol: String,
    val id_tipo: Int
)
