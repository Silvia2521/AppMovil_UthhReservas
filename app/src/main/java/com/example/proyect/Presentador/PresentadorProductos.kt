import com.example.proyect.Contratos.Contrato
import com.example.proyect.Modelos.Producto
import com.example.proyect.Modelos.ProductosModelo
import com.example.proyect.Modelos.RespuestaLogin

class PresentadorProductos(private val vista: Contrato.VistaProducto) :
    Contrato.PresentadorProductos {

    private val modelo = ProductosModelo(this)

    override fun cargarProductos() {
        modelo.obtenerProductos()
    }

    override fun productosSuccess(productos: List<Producto>) {
        vista.mostrarProductos(productos)
    }

    override fun productosError(msg: String) {
        vista.mostrarErrorProductos(msg)
    }
}
