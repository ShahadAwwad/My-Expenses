package com.example.masrofi

import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.FirebaseFirestore

// Shared file: reference to the "expenses" collection in Firestore (used by all operation files)
object Db {
    val expenses: CollectionReference
        get() = FirebaseFirestore.getInstance().collection("expenses")
}
