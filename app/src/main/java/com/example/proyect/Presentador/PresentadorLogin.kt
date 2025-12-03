import com.example.proyect.Contratos.Contrato
import com.example.proyect.Modelos.LoginModelo
import com.example.proyect.Modelos.RespuestaLogin

class PresentadorLogin(private val vista: Contrato.VistaLogin) : Contrato.Presentador {

    private val modeloLogin = LoginModelo(this)

    override fun login(usuario: String, contrasena: String) {
        modeloLogin.login(usuario, contrasena)
    }
    override fun loginSuccess(body: RespuestaLogin) {
        vista.mostrarMensaje("Bienvenido ${body.nombre}")

        vista.loginExitoso(body.nombre, body.rol)
    }

    override fun loginError(msg: String) {
        vista.mostrarMensaje(msg)
    }
}

