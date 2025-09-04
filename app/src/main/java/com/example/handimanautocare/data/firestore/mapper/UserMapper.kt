package com.example.handimanautocare.data.firestore.mapper

import com.example.handimanautocare.data.firestore.dto.UserDto
import com.example.handimanautocare.domain.entities.UserProfile


// data/firestore/mapper/UserMapper.kt
fun UserDto.toDomain(uid: String) = UserProfile(
    uid = uid,
    name = name,
    phone = phone,
    email = email,
    createdAtMs = createdAt?.toDate()?.time ?: 0L,
    avatarUrl = avatarUrl
)

/*
// For writes we usually send a Map so we can use server timestamps:
fun UserProfile.toFirestoreUpdateMap(updateNamePhone: Boolean = false): Map<String, Any?> =
    buildMap {
        if (updateNamePhone) {
            put("name", name)
            put("phone", phone)
        }
        // never overwrite createdAt from client
        put("updatedAt", com.google.firebase.firestore.FieldValue.serverTimestamp())
    }

 */
