package com.example.proyect.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyect.Modelos.DetalleSala
import com.example.proyect.R
import com.example.proyect.Modelos.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class detalle_producto : AppCompatActivity() {

    private lateinit var imgDetalle: ImageView
    private lateinit var tvTitulo: TextView
    private lateinit var containerSections: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle_producto)

        imgDetalle = findViewById(R.id.imgDetalle)
        tvTitulo = findViewById(R.id.tvTituloDetalle)
        containerSections = findViewById(R.id.containerSecciones)

        val id = intent.getIntExtra("producto_id", 0)
        val tituloIntent = intent.getStringExtra("producto_titulo")

        if (!tituloIntent.isNullOrEmpty()) {
            tvTitulo.text = tituloIntent
        }

        val imgRes = when (id) {
            1 -> R.drawable.sala_computo
            2 -> R.drawable.sala_reuniones
            3 -> R.drawable.sala_video
            4 -> R.drawable.sala_lectura
            else -> R.drawable.defecto
        }
        imgDetalle.setImageResource(imgRes)

        if (id > 0) {
            cargarDetalle(id)
        } else {
            Toast.makeText(this, "ID inválido", Toast.LENGTH_SHORT).show()
        }
    }

    private fun cargarDetalle(id: Int) {
        val call = RetrofitClient.apiService.obtenerDetalle(id)
        call.enqueue(object : Callback<DetalleSala> {
            override fun onResponse(call: Call<DetalleSala>, response: Response<DetalleSala>) {
                val body = response.body()
                if (body != null) {
                    mostrarDetalle(body)
                } else {
                    Toast.makeText(this@detalle_producto, "No hay detalle", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<DetalleSala>, t: Throwable) {
                Toast.makeText(this@detalle_producto, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun mostrarDetalle(detalle: DetalleSala) {
        tvTitulo.text = detalle.titulo
        containerSections.removeAllViews()
        val inflater = LayoutInflater.from(this)

        detalle.secciones.forEach { seccion ->
            val cardView = inflater.inflate(R.layout.card_seccion, containerSections, false)
            val tvCat = cardView.findViewById<TextView>(R.id.tvSeccionTitulo)
            val llItems = cardView.findViewById<LinearLayout>(R.id.llSeccionItems)

            tvCat.text = seccion.categoria

            seccion.items.forEach { itemText ->
                val item = inflater.inflate(R.layout.item_feature, llItems, false)
                val tv = item.findViewById<TextView>(R.id.tvFeature)
                tv.text = itemText
                llItems.addView(item)
            }

            containerSections.addView(cardView)
        }
    }
}
