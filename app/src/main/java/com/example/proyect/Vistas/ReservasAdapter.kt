import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.proyect.Modelos.Reserva
import com.example.proyect.R
import java.text.SimpleDateFormat
import java.util.*

class ReservasAdapter(private var items: List<Reserva>) :
    RecyclerView.Adapter<ReservasAdapter.Holder>() {

    inner class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val tvFolio: TextView = view.findViewById(R.id.tvFolio)
        val tvFecha: TextView = view.findViewById(R.id.tvFecha)
        val tvHoraIni: TextView = view.findViewById(R.id.tvHoraIni)
        val tvHoraFin: TextView = view.findViewById(R.id.tvHoraFin)
        val tvSala: TextView = view.findViewById(R.id.tvSala)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_reserva_row, parent, false)
        return Holder(v)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val r = items[position]

        holder.tvFolio.text = r.folio?.toString() ?: ""

        holder.tvFecha.text = try {
            val sdfInp = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val sdfOut = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            if (!r.fecha.isNullOrEmpty()) {
                val clean = r.fecha!!.split(" ")[0]
                val d = sdfInp.parse(clean)
                if (d != null) sdfOut.format(d) else r.fecha
            } else ""
        } catch (e: Exception) {
            r.fecha ?: ""
        }

        // Hora: 14:47:00 -> 14:47
        holder.tvHoraIni.text = try {
            if (!r.hora_inicio.isNullOrEmpty()) {
                val tIn = r.hora_inicio!!.split(" ")[0] // si viene "2025-11-28 14:47:00"
                val inFmt = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                val outFmt = SimpleDateFormat("HH:mm", Locale.getDefault())
                val d = inFmt.parse(tIn)
                if (d != null) outFmt.format(d) else tIn
            } else ""
        } catch (e: Exception) {
            r.hora_inicio ?: ""
        }

        holder.tvHoraFin.text = try {
            if (!r.hora_fin.isNullOrEmpty()) {
                val tIn = r.hora_fin!!.split(" ")[0]
                val inFmt = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                val outFmt = SimpleDateFormat("HH:mm", Locale.getDefault())
                val d = inFmt.parse(tIn)
                if (d != null) outFmt.format(d) else tIn
            } else ""
        } catch (e: Exception) {
            r.hora_fin ?: ""
        }

        holder.tvSala.text = r.sala ?: ""
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newList: List<Reserva>) {
        items = newList
        notifyDataSetChanged()
    }
}
