package com.example.masrofi

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

// Main screen: shows the list and calls the Read and Delete operations
class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ExpenseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.rvExpenses)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)

        adapter = ExpenseAdapter(
            onClick = { openEdit(it) },
            onDelete = { DeleteExpense.confirmAndDelete(this, it) }
        )
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }

        ReadExpenses.listen(
            this,
            onResult = { list ->
                adapter.submit(list)
                tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
            },
            onError = {
                Toast.makeText(this, "Could not load data, check your internet connection", Toast.LENGTH_LONG).show()
            }
        )
    }

    private fun openEdit(e: Expense) {
        val i = Intent(this, AddEditActivity::class.java)
        i.putExtra("id", e.id)
        i.putExtra("name", e.name)
        i.putExtra("amount", e.amount)
        i.putExtra("date", e.date)
        i.putExtra("category", e.category)
        startActivity(i)
    }
}
