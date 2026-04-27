package com.example.reservasalojamiento

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CitaAdapter(
    private var listaReservas: List<Reservas>,
    private val onEliminarClick: (Int) -> Unit
) : RecyclerView.Adapter<CitaAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtNombre: TextView = view.findViewById(R.id.txtNombre)
        val txtFechaHora: TextView = view.findViewById(R.id.txtFechaHora)
        val txtTipo: TextView = view.findViewById(R.id.txtTipo)
        val txtTelefono: TextView = view.findViewById(R.id.txtTelefono)
        val txtNotas: TextView = view.findViewById(R.id.txtNotas)
        val btnEliminar: Button = view.findViewById(R.id.btnEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cita, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val reserva = listaReservas[position]
        holder.txtNombre.text = "Nombre: ${reserva.nombre}"
        holder.txtFechaHora.text = "Fecha: ${reserva.fecha}"
        holder.txtTipo.text = "Tipo: ${reserva.tipo}"
        holder.txtTelefono.text = "Teléfono: ${reserva.telefono}"
        holder.txtNotas.text = "Notas: ${reserva.notas}"
        
        holder.btnEliminar.setOnClickListener {
            onEliminarClick(reserva.id)
        }
    }

    override fun getItemCount() = listaReservas.size

    fun updateData(nuevaLista: List<Reservas>) {
        listaReservas = nuevaLista
        notifyDataSetChanged()
    }
}