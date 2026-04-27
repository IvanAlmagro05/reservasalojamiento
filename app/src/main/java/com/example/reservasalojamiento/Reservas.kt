package com.example.reservasalojamiento

data class Reservas(
    val id: Int,
    val nombre: String,
    val fecha: String,
    val tipo: String,
    val telefono: String,
    val notas: String
)