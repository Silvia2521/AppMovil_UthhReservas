package com.example.proyect.Vistas


import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.proyect.Modelos.Producto
import com.example.proyect.R
import coil.load


class ProductosAdapter(
    private var productos: List<Producto>,
    private val onItemClick: (Producto) -> Unit
) : RecyclerView.Adapter<ProductosAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgSala: ImageView = itemView.findViewById(R.id.imgSala)
        val txtTitulo: TextView = itemView.findViewById(R.id.txtTitulo)
        val txtDescripcion: TextView = itemView.findViewById(R.id.txtDescripcion)
        val btnDetalles: TextView = itemView.findViewById(R.id.btnDetalles)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_item_producto, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = productos.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val producto = productos[position]

        holder.txtTitulo.text = producto.titulo
        holder.txtDescripcion.text = producto.descripcion

        val imgRes = when (producto.id) {
            1 -> R.drawable.sala_computo
            2 -> R.drawable.sala_reuniones
            3 -> R.drawable.sala_video
            4 -> R.drawable.sala_lectura

            else -> R.drawable.defecto
        }

        holder.imgSala.setImageResource(imgRes)

        holder.itemView.setOnClickListener { onItemClick(producto) }
        holder.btnDetalles.setOnClickListener { onItemClick(producto) }
    }

    fun updateList(nuevos: List<Producto>) {
        productos = nuevos
        notifyDataSetChanged()
    }
}