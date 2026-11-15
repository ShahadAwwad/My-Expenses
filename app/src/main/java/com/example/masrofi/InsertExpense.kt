package com.example.masrofi

// Operation: INSERT (add a new record) + input validation
// Owner: Shahad Awwad

object InsertExpense {

    // Validation functions
    fun nameError(name: String): String? =
        if (name.trim().length < 2)
            "Expense name must be at least 2 characters"
        else null

    fun amountError(amount: Double?): String? =
        when {
            amount == null -> "Enter a valid amount"
            amount <= 0 -> "Amount must be greater than zero"
            amount > 100000 -> "Amount is too high"
            else -> null
        }

    fun dateError(date: String): String? =
        if (date.isBlank()) "Choose a date" else null

    // Adds a new expense to Firebase
    fun add(expense: Expense, onSuccess: () -> Unit, onError: () -> Unit) {
        Db.expenses.add(expense)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError() }
    }
}
