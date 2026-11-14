package com.example.masrofi

// Operation: UPDATE (edit an existing record)
// Owner: ____________
object UpdateExpense {

    // Saves the changes to the expense with this id
    fun update(id: String, expense: Expense, onSuccess: () -> Unit, onError: () -> Unit) {
        Db.expenses.document(id).set(expense)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError() }
    }
}
