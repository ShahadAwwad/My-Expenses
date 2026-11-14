package com.example.masrofi

import android.app.Activity
import com.google.firebase.firestore.Query

// Operation: READ (read records and show them live)
// Owner: ____________
object ReadExpenses {

    // Listens for any change in Firebase and returns the updated list (live updates)
    fun listen(
        activity: Activity,
        onResult: (List<Expense>) -> Unit,
        onError: () -> Unit
    ) {
        Db.expenses
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener(activity) { snap, error ->
                if (error != null || snap == null) {
                    onError()
                } else {
                    onResult(snap.toObjects(Expense::class.java))
                }
            }
    }
}
