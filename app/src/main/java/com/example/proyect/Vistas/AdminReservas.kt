package com.example.proyect.Vistas

import ReservasAdapter
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.proyect.Contratos.Contrato
import com.example.proyect.Modelos.Reserva
import com.example.proyect.Presentadores.PresentadorReservas
import com.example.proyect.R

class AdminReservas : AppCompatActivity(), Contrato.VistaReservas {

    private lateinit var presentador: PresentadorReservas
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: ReservasAdapter
    private lateinit var progress: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_reservas)

        recycler = findViewById(R.id.rvReservas)
        progress = findViewById(R.id.progressBar)

        adapter = ReservasAdapter(listOf())
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        val divider = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        recycler.addItemDecoration(divider)


        presentador = PresentadorReservas(this)
        presentador.cargarReservas()
    }

    override fun mostrarReservas(reservas: List<Reserva>) {
        adapter.updateList(reservas)
    }


    override fun mostrarError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
    }

    override fun mostrarCargando(show: Boolean) {
        progress.visibility = if (show) View.VISIBLE else View.GONE
    }
}
