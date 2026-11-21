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
import com.google.firebase.firestore.ListenerRegistration

// Main screen: shows the list and calls the Read and Delete operations
class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ExpenseAdapter
    private lateinit var tvEmpty: TextView
    private lateinit var tvTotal: TextView

    private var expensesListener: ListenerRegistration? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv = findViewById<RecyclerView>(R.id.rvExpenses)

        tvEmpty = findViewById(R.id.tvEmpty)
        tvTotal = findViewById(R.id.tvTotal)

        adapter = ExpenseAdapter(
            onClick = { openEdit(it) },
            onDelete = { DeleteExpense.confirmAndDelete(this, it) }
        )

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }
    }

    // Start listening whenever the main screen becomes active
    override fun onStart() {
        super.onStart()

        expensesListener?.remove()

        expensesListener = ReadExpenses.listen(
            onResult = { list ->

                adapter.submit(list)

                tvEmpty.visibility =
                    if (list.isEmpty()) View.VISIBLE else View.GONE

                val total = list.sumOf { it.amount }

                tvTotal.text = String.format(
                    java.util.Locale.US,
                    "%.3f SR",
                    total
                )
            },
            onError = {
                Toast.makeText(
                    this,
                    "Could not load data, check your internet connection",
                    Toast.LENGTH_LONG
                ).show()
            }
        )
    }

    // Stop listening when the main screen is no longer active
    override fun onStop() {
        expensesListener?.remove()
        expensesListener = null

        super.onStop()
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
