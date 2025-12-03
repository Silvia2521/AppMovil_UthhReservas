package com.example.proyect.Modelos

import com.example.proyect.Contratos.Contrato
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.util.Log

class ProductosModelo(private val presentador: Contrato.PresentadorProductos) : Contrato.ModeloProductos {

    override fun obtenerProductos() {
        val call = RetrofitClient.apiService.obtenerProductos()
        call.enqueue(object : Callback<List<Producto>> {
            override fun onResponse(call: Call<List<Producto>>, response: Response<List<Producto>>) {
                val body = response.body()
                Log.d("ProductosModelo", "Response body: $body")
                if (body != null) {
                    (presentador as Contrato.PresentadorProductos).productosSuccess(body)
                } else {
                    (presentador as Contrato.PresentadorProductos).productosError("No se encontraron productos")
                }
            }

            override fun onFailure(call: Call<List<Producto>>, t: Throwable) {
                (presentador as Contrato.PresentadorProductos).productosError("Error: ${t.message}")
            }
        })
    }

    companion object
}
