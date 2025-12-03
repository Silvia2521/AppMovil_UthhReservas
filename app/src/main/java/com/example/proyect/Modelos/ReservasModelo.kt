package com.example.proyect.Modelos

import android.util.Log
import com.example.proyect.Contratos.Contrato
import com.example.proyect.Presentadores.PresentadorReservas
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ReservasModelo(private val presentador: Contrato.PresentadorReservas) : Contrato.ModeloReservas {
    override fun obtenerReservas() {
        val call = RetrofitClient.apiService.obtenerReservas()
        call.enqueue(object : Callback<ReservaResponse> {
            override fun onResponse(call: Call<ReservaResponse>, response: Response<ReservaResponse>) {
                val body = response.body()
                Log.d("ReservasModelo", "Response body: $body")
                if (response.isSuccessful && body != null && body.success) {
                    (presentador as PresentadorReservas).onReservasObtenidas(body.data)
                } else {
                    val msg = body?.message ?: "Error al obtener reservas"
                    (presentador as PresentadorReservas).onReservasError(msg)
                }
            }
            override fun onFailure(call: Call<ReservaResponse>, t: Throwable) {
                (presentador as PresentadorReservas).onReservasError("Error: ${t.message}")
            }
        })
    }
}
