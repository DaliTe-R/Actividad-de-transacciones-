package com.example.appsemana1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appsemana1.entitles.Transaction
import com.example.appsemana1.entitles.TransactionAdapter
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.recyclerContacts)
        recycler.layoutManager = LinearLayoutManager(this)

        // Lista de transacciones de prueba
        val transactions = listOf(
            Transaction("TRANSACCION", "Compra en Supermercado", 150.75, "2024-01-15 10:30"),
            Transaction("DEVOLUCION", "Devolución Zapatos", 89.99, "2024-01-15 14:20"),
            Transaction("TRANSACCION", "Restaurante Italiano", 75.50, "2024-01-14 19:45"),
            Transaction("TRANSACCION", "Gasolina", 45.00, "2024-01-14 08:15"),
            Transaction("DEVOLUCION", "Devolución Libro", 25.99, "2024-01-13 16:30"),
            Transaction("TRANSACCION", "Cine", 32.00, "2024-01-13 20:00"),
            Transaction("TRANSACCION", "Ropa Deportiva", 120.00, "2024-01-12 11:20"),
            Transaction("DEVOLUCION", "Devolución Electrónica", 199.99, "2024-01-12 15:45"),
            Transaction("TRANSACCION", "Farmacia", 28.50, "2024-01-11 09:30"),
            Transaction("TRANSACCION", "Libros", 65.25, "2024-01-11 13:15")
        )

        recycler.adapter = TransactionAdapter(transactions)
    }
}