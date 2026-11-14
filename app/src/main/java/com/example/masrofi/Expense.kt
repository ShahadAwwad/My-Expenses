package com.example.masrofi

import com.google.firebase.firestore.DocumentId

// Data shape: default values are required so Firestore can convert data into an object
data class Expense(
    @DocumentId var id: String = "",
    var name: String = "",
    var amount: Double = 0.0,
    var date: String = "",      // format: yyyy-MM-dd
    var category: String = ""
)
