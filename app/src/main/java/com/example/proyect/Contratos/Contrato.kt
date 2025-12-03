package com.example.proyect.Contratos

import com.example.proyect.Modelos.Producto
import com.example.proyect.Modelos.Reserva
import com.example.proyect.Modelos.RespuestaLogin

interface Contrato {

    interface VistaLogin {
        fun mostrarMensaje(msg: String)
        fun loginExitoso(nombre: String, rol: String)

    }
    interface VistaProducto {

        fun mostrarProductos(productos: List<Producto>)
        fun mostrarErrorProductos(msg: String)
    }

    interface VistaReservas {
        fun mostrarReservas(reservas: List<Reserva>)
        fun mostrarError(msg: String)
        fun mostrarCargando(show: Boolean)
    }

    interface Presentador {
        fun login(usuario: String, contrasena: String)
        fun loginSuccess(body: RespuestaLogin)
        fun loginError(string: String)

    }

    interface PresentadorProductos {

        fun cargarProductos()
        fun productosSuccess(productos: List<Producto>)
        fun productosError(msg: String)
    }

    interface PresentadorReservas {
        fun cargarReservas()
    }


    interface ModeloLogin {
        fun login(usuario: String, contrasena: String)

    }

    interface ModeloProductos{
        fun obtenerProductos()

    }

    interface ModeloReservas {
        fun obtenerReservas()
    }
}
