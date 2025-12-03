package com.example.proyect.Vistas

import PresentadorLogin
import PresentadorProductos
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.proyect.Contratos.Contrato
import com.example.proyect.Modelos.Producto
import com.example.proyect.R

class inicioU : AppCompatActivity(), Contrato.VistaProducto {

    private lateinit var presentador: PresentadorProductos
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: ProductosAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio_u)

        presentador = PresentadorProductos(this)

        recycler = findViewById(R.id.recyclerProductos)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = ProductosAdapter(listOf()) { producto ->
            val intent = Intent(this, detalle_producto::class.java)
            intent.putExtra("producto_id", producto.id)
            intent.putExtra("producto_titulo", producto.titulo)
            intent.putExtra("producto_imagen", producto.imagenUrl)
            startActivity(intent)
        }

        recycler.adapter = adapter

        presentador.cargarProductos()
    }

    override fun mostrarProductos(productos: List<Producto>) {
        adapter.updateList(productos)
    }

    override fun mostrarErrorProductos(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

}
