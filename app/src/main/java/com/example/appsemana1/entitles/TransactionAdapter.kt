package com.example.appsemana1.entitles

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.appsemana1.R

class TransactionAdapter(private val transactions: List<Transaction>) :
    RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    class TransactionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTipo: TextView = itemView.findViewById(R.id.tvTipo)
        val tvDescripcion: TextView = itemView.findViewById(R.id.tvDescripcion)
        val tvMonto: TextView = itemView.findViewById(R.id.tvMonto)
        val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transactions, parent, false)
        return TransactionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactions[position]

        holder.tvTipo.text = transaction.tipo
        holder.tvDescripcion.text = transaction.descripcion
        holder.tvMonto.text = String.format("S/%.2f", transaction.monto)
        holder.tvFecha.text = transaction.fecha

        // Cambiar color según el tipo de transacción
        val colorRes = if (transaction.tipo == "TRANSACCION") {
            android.R.color.holo_red_dark
        } else {
            android.R.color.holo_blue_dark
        }

        val color = ContextCompat.getColor(holder.itemView.context, colorRes)
        holder.tvMonto.setTextColor(color)
    }

    override fun getItemCount(): Int = transactions.size
}