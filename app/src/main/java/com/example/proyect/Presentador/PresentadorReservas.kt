package com.example.proyect.Presentadores

import com.example.proyect.Contratos.Contrato
import com.example.proyect.Modelos.ReservasModelo
import com.example.proyect.Modelos.Reserva

class PresentadorReservas(private val vista: Contrato.VistaReservas) : Contrato.PresentadorReservas {
    private val modelo = ReservasModelo(this)

    override fun cargarReservas() {
        vista.mostrarCargando(true)
        modelo.obtenerReservas()
    }

    fun onReservasObtenidas(reservas: List<Reserva>) {
        vista.mostrarCargando(false)
        vista.mostrarReservas(reservas)
    }

    fun onReservasError(msg: String) {
        vista.mostrarCargando(false)
        vista.mostrarError(msg)
    }
}
