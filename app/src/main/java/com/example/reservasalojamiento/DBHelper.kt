package com.example.reservasalojamiento

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "reservasAlojamiento.db", null, 2) {
    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(
            """
            CREATE TABLE reservasAlojamiento(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            nombre TEXT,
            fecha TEXT,
            tipo TEXT,
            telefono TEXT,
            notas TEXT
            )
            """)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS reservasAlojamiento")
        onCreate(db)
    }

    fun insertarReserva(nombre: String, fecha: String, tipo: String, telefono: String, notas: String): Long {
        val values = ContentValues().apply {
            put("nombre", nombre)
            put("fecha", fecha)
            put("tipo", tipo)
            put("telefono", telefono)
            put("notas", notas)
        }
        return writableDatabase.insert("reservasAlojamiento", null, values)
    }

    @SuppressLint("Range")
    fun obtenerReservas(): List<Reservas> {
        val lista = mutableListOf<Reservas>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM reservasAlojamiento", null)
        if (cursor.moveToFirst()) {
            do {
                val reserva = Reservas(
                    cursor.getInt(cursor.getColumnIndex("id")),
                    cursor.getString(cursor.getColumnIndex("nombre")),
                    cursor.getString(cursor.getColumnIndex("fecha")),
                    cursor.getString(cursor.getColumnIndex("tipo")),
                    cursor.getString(cursor.getColumnIndex("telefono")),
                    cursor.getString(cursor.getColumnIndex("notas"))
                )
                lista.add(reserva)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }

    fun eliminarReserva(id: Int): Int {
        val db = writableDatabase
        return db.delete("reservasAlojamiento", "id=?", arrayOf(id.toString()))
    }
}