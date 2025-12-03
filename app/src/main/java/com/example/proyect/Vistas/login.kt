package com.example.proyect.Vistas

import PresentadorLogin
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyect.Contratos.Contrato
import com.example.proyect.R


class login : AppCompatActivity(), Contrato.VistaLogin {

    private lateinit var presentador: PresentadorLogin
    private lateinit var btnIniciarSesion: Button
    private lateinit var txtCorreo: EditText
    private lateinit var txtContrasena: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        btnIniciarSesion = findViewById(R.id.btnIniciarSesion)
        txtCorreo = findViewById(R.id.txtCorreo)
        txtContrasena = findViewById(R.id.txtContrasena)

        presentador = PresentadorLogin(this)

        btnIniciarSesion.setOnClickListener {
            presentador.login(
                txtCorreo.text.toString(),
                txtContrasena.text.toString()
            )
        }
    }

    override fun mostrarMensaje(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

    override fun loginExitoso(nombre: String, rol: String) {

        when (rol) {
            "Administrador" -> {
                startActivity(Intent(this, inicioU::class.java))
            }
            "Recepcionista" -> {
                startActivity(Intent(this, AdminReservas::class.java))
            }
            else -> {
                mostrarMensaje("Rol no reconocido")
            }
        }
    }

}
