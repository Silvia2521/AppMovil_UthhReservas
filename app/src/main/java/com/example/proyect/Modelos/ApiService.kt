package com.example.proyect.Modelos;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET
import retrofit2.http.POST;

interface ApiService {

    @FormUrlEncoded
    @POST("api.php")
    fun login(
        @Field("correo") correo: String,
        @Field("contrasena") contrasena: String
    ): Call<RespuestaLogin>

    @GET("Apicatalogo.php")
    fun obtenerProductos(): Call<List<Producto>>

    @GET("apiSalas.php")
    fun obtenerDetalle(@retrofit2.http.Query("id") id: Int): Call<DetalleSala>



    @GET("apiReservasActivas.php")
    fun obtenerReservas(): Call<ReservaResponse>
}
