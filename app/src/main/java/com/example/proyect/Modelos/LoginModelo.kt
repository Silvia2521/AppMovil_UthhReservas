package com.example.proyect.Modelos

import PresentadorLogin
import android.util.Log
import com.example.proyect.Contratos.Contrato
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginModelo(private val presentador: Contrato.Presentador) : Contrato.ModeloLogin {

    override fun login(usuario: String, contrasena: String) {

        val call = RetrofitClient.apiService.login(usuario, contrasena)

        call.enqueue(object : Callback<RespuestaLogin> {

            override fun onResponse(
                call: Call<RespuestaLogin>,
                response: Response<RespuestaLogin>
            ) {
                val body = response.body()
                Log.d("LoginModelo", "Response body: $body")
                if (body != null && body.success) {
                    (presentador as PresentadorLogin).loginSuccess(body)
                } else {
                    (presentador as PresentadorLogin).loginError("Datos incorrectos")
                }
            }

            override fun onFailure(call: Call<RespuestaLogin>, t: Throwable) {
                (presentador as Contrato.Presentador).loginError("Error: ${t.message}")
            }
        })
    }



}
