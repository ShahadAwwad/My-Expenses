package com.example.masrofi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale
// Shows each expense in the list
class ExpenseAdapter(
    private val onClick: (Expense) -> Unit,
    private val onDelete: (Expense) -> Unit
) : RecyclerView.Adapter<ExpenseAdapter.VH>() {

    private var items: List<Expense> = emptyList()

    fun submit(list: List<Expense>) {
        items = list
        notifyDataSetChanged()
    }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val name: TextView = v.findViewById(R.id.tvName)
        val details: TextView = v.findViewById(R.id.tvDetails)
        val amount: TextView = v.findViewById(R.id.tvAmount)
        val delete: ImageButton = v.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_expense, parent, false)
        return VH(v)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val e = items[position]
        holder.name.text = e.name
        holder.details.text = "${e.category} • ${e.date}"
        holder.amount.text = String.format(
            Locale.US, "%.2f SR", e.amount
        )
        holder.itemView.setOnClickListener { onClick(e) }
        holder.delete.setOnClickListener { onDelete(e) }
    }
}
