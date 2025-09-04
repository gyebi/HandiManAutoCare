package com.example.handimanautocare.data.firestore.source

import androidx.compose.ui.text.LinkAnnotation.Url
import com.example.handimanautocare.data.firestore.dto.UserDto
import com.example.handimanautocare.data.firestore.mapper.toDomain
import com.example.handimanautocare.domain.entities.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import kotlin.jvm.java

class FirestoreUsersDataSource(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth
) {
    private fun users() = db.collection("users")
    private fun uid(): String = requireNotNull(auth.currentUser?.uid) { "No user signed in" }

    // Real-time profile of the current user
    fun currentUserFlow(): Flow<UserProfile?> = callbackFlow {
        val reg = users().document(uid()).addSnapshotListener { doc, e ->
            if (e != null) { close(e); return@addSnapshotListener }
            if (doc == null || !doc.exists()) { trySend(null); return@addSnapshotListener }
            val dto = doc.toObject(UserDto::class.java) ?: UserDto()
            trySend(dto.toDomain(doc.id))
        }
        awaitClose { reg.remove() }
    }

    // Create user doc on first login; keep server timestamps authoritative
    suspend fun ensureProfileFromAuth() {
        val u = auth.currentUser ?: return
        db.runTransaction { tx ->
            val ref = users().document(u.uid)
            val snap = tx.get(ref)
            if (!snap.exists()) {
                tx.set(ref, mapOf(
                    "name" to (u.displayName ?: ""),
                    "phone" to (u.phoneNumber ?: ""),
                    "email" to (u.email ?: ""),
                    "avatarUrl" to null,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ))
            } else {
                tx.update(ref, "updatedAt", FieldValue.serverTimestamp())
            }
        }.await()
    }
}