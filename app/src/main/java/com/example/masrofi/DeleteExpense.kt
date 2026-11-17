package com.example.masrofi

import android.content.Context
import android.widget.Toast
import androidx.appcompat.app.AlertDialog

// Operation: DELETE (remove a record) with a confirmation dialog
// Owner: Ahad Almutairi
object DeleteExpense {

    // Deletes the expense from Firebase
    fun delete(id: String, onSuccess: () -> Unit, onError: () -> Unit) {
        Db.expenses.document(id).delete()
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError() }
    }

    // Shows a confirmation dialog and deletes if the user agrees
    fun confirmAndDelete(context: Context, expense: Expense) {
        AlertDialog.Builder(context)

            .setTitle("Delete this expense?")
            .setMessage("\"${expense.name}\" (${expense.amount} SAR, ${expense.date}) will be deleted. This can't be undone.")
            .setPositiveButton("Delete") { _, _ ->
                delete(
                    expense.id,
                    onSuccess = { Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show() },
                    onError = { Toast.makeText(context, "Delete failed, please try again", Toast.LENGTH_LONG).show() }
                )
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
