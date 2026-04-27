package com.example.reservasalojamiento

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var db: DBHelper
    private lateinit var calendarView: CalendarView
    private lateinit var btnNuevaReserva: Button
    private lateinit var recyclerReservas: RecyclerView
    private lateinit var adapter: CitaAdapter
    private var fechaSeleccionada: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DBHelper(this)
        calendarView = findViewById(R.id.calendarView)
        btnNuevaReserva = findViewById(R.id.btnNuevaReserva)
        recyclerReservas = findViewById(R.id.recyclerReservas)

        // SOLUCIÓN PARA EL SCROLL SIN TOCAR EL XML:
        // Configuramos las restricciones por código para que el RecyclerView
        // sepa que debe terminar al final de la pantalla y activar el scroll.
        val mainLayout = findViewById<ConstraintLayout>(R.id.main)
        val constraintSet = ConstraintSet()
        constraintSet.clone(mainLayout)
        // Forzamos a que la altura sea "0dp" (match constraint) y se pegue al fondo
        constraintSet.constrainHeight(R.id.recyclerReservas, ConstraintSet.MATCH_CONSTRAINT)
        constraintSet.connect(R.id.recyclerReservas, ConstraintSet.BOTTOM, ConstraintSet.PARENT_ID, ConstraintSet.BOTTOM)
        constraintSet.applyTo(mainLayout)

        // Inicializar fecha actual
        val calendar = Calendar.getInstance()
        fechaSeleccionada = "${calendar.get(Calendar.DAY_OF_MONTH)}/${calendar.get(Calendar.MONTH) + 1}/${calendar.get(Calendar.YEAR)}"

        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            fechaSeleccionada = "$dayOfMonth/${month + 1}/$year"
        }

        btnNuevaReserva.setOnClickListener {
            mostrarDialogoNuevaReserva()
        }

        configurarRecyclerView()
    }

    private fun configurarRecyclerView() {
        val lista = db.obtenerReservas()
        adapter = CitaAdapter(lista) { id ->
            db.eliminarReserva(id)
            actualizarLista()
        }
        recyclerReservas.layoutManager = LinearLayoutManager(this)
        recyclerReservas.adapter = adapter
    }

    private fun actualizarLista() {
        adapter.updateData(db.obtenerReservas())
    }

    private fun mostrarDialogoNuevaReserva() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Nueva Reserva para el $fechaSeleccionada")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 20, 50, 20)

        val inputNombre = EditText(this)
        inputNombre.hint = "Nombre del cliente"
        layout.addView(inputNombre)

        val inputTipo = EditText(this)
        inputTipo.hint = "Tipo de alojamiento (Suite, Doble, etc.)"
        layout.addView(inputTipo)

        val inputTelefono = EditText(this)
        inputTelefono.hint = "Teléfono de contacto"
        layout.addView(inputTelefono)

        val inputNotas = EditText(this)
        inputNotas.hint = "Notas adicionales"
        layout.addView(inputNotas)

        builder.setView(layout)

        builder.setPositiveButton("Guardar") { _, _ ->
            val nombre = inputNombre.text.toString()
            val tipo = inputTipo.text.toString()
            val telefono = inputTelefono.text.toString()
            val notas = inputNotas.text.toString()

            if (nombre.isNotEmpty() && tipo.isNotEmpty()) {
                db.insertarReserva(nombre, fechaSeleccionada, tipo, telefono, notas)
                actualizarLista()
                Toast.makeText(this, "Reserva guardada", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Por favor, completa los campos principales", Toast.LENGTH_SHORT).show()
            }
        }

        builder.setNegativeButton("Cancelar", null)
        builder.show()
    }
}