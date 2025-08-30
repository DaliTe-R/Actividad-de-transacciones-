package com.example.appsemana1.entitles

data class Transaction(
    val tipo: String,
    val descripcion: String,
    val monto: Double,
    val fecha: String
)