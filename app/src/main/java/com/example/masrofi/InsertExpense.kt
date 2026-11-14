package com.example.masrofi

// Operation: INSERT (add a new record) + input validation
// Owner: ____________
object InsertExpense {

    // Validation functions: return an error message, or null if the value is valid
    fun nameError(name: String): String? =
        if (name.isBlank()) "Enter the expense name" else null

    fun amountError(amount: Double?): String? =
        if (amount == null || amount <= 0) "Enter a valid amount greater than zero" else null

    fun dateError(date: String): String? =
        if (date.isBlank()) "Choose a date" else null

    // Adds a new expense to Firebase
    fun add(expense: Expense, onSuccess: () -> Unit, onError: () -> Unit) {
        Db.expenses.add(expense)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError() }
    }
}
