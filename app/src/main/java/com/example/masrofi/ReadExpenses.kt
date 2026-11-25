package com.example.masrofi

import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query

// Operation: READ (read records and show them live)
// Owner: Lama ALanazi
object ReadExpenses {

    // Listens for changes in Firebase
    fun listen(
        onResult: (List<Expense>) -> Unit,
        onError: () -> Unit
    ): ListenerRegistration {

        return Db.expenses
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { snap, error ->

                if (error != null || snap == null) {
                    onError()
                } else {
                    onResult(
                        snap.toObjects(Expense::class.java)
                    )
                }
            }
    }
}
