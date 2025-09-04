package com.example.handimanautocare

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore



fun saveUserToFirestore(userId: String, name: String, phone: String, email: String) {
    val db = FirebaseFirestore.getInstance()
    val user = hashMapOf(
        "name" to name,
        "phone" to phone,
        "email" to email,
        "createdAt" to System.currentTimeMillis()
    )

    db.collection("users")
        .document(userId)
        .set(user)
        .addOnSuccessListener {
            Log.d("Firestore", "User saved successfully!")
        }
        .addOnFailureListener { e ->
            Log.w("Firestore", "Error saving user", e)
        }
}
