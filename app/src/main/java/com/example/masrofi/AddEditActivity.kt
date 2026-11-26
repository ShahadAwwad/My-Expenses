package com.example.masrofi

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import java.util.Locale

class AddEditActivity : AppCompatActivity() {

    private var expenseId: String? = null

    private val categories = listOf(
        "Food",
        "Transport",
        "Shopping",
        "Bills",
        "Entertainment",
        "Other"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        val btnBack = findViewById<Button>(R.id.btnBack)
        val etName = findViewById<EditText>(R.id.etName)
        val etAmount = findViewById<EditText>(R.id.etAmount)
        val etDate = findViewById<EditText>(R.id.etDate)
        val spCategory = findViewById<Spinner>(R.id.spCategory)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnBack.setOnClickListener {
            finish()
        }

        spCategory.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        expenseId = intent.getStringExtra("id")

        if (expenseId != null) {
            title = "Edit expense"

            etName.setText(intent.getStringExtra("name"))
            etAmount.setText(
                intent.getDoubleExtra("amount", 0.0).toString()
            )
            etDate.setText(intent.getStringExtra("date"))

            val pos = categories.indexOf(
                intent.getStringExtra("category")
            )

            if (pos >= 0) {
                spCategory.setSelection(pos)
            }

            btnSave.text = "Save changes"

        } else {
            title = "Add expense"
        }

        etDate.setOnClickListener {
            val c = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, y, m, d ->
                    etDate.setText(
                        String.format(
                            Locale.US,
                            "%04d-%02d-%02d",
                            y,
                            m + 1,
                            d
                        )
                    )
                },
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnSave.setOnClickListener {

            val name = etName.text.toString().trim()
            val amount = etAmount.text.toString().trim().toDoubleOrNull()
            val date = etDate.text.toString().trim()

            val nameErr = InsertExpense.nameError(name)

            if (nameErr != null) {
                etName.error = nameErr
                return@setOnClickListener
            }

            val amountErr = InsertExpense.amountError(amount)

            if (amountErr != null) {
                etAmount.error = amountErr
                return@setOnClickListener
            }

            val dateErr = InsertExpense.dateError(date)

            if (dateErr != null) {
                etDate.error = dateErr
                return@setOnClickListener
            }

            val expense = Expense(
                name = name,
                amount = amount!!,
                date = date,
                category = spCategory.selectedItem.toString()
            )

            val onSuccess: () -> Unit = {
                Toast.makeText(
                    this,
                    "Saved",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }

            val onError: () -> Unit = {
                Toast.makeText(
                    this,
                    "Save failed, check your internet connection",
                    Toast.LENGTH_LONG
                ).show()
            }

            val id = expenseId

            if (id == null) {
                InsertExpense.add(expense, onSuccess, onError)
            } else {
                UpdateExpense.update(id, expense, onSuccess, onError)
            }
        }
    }
}
