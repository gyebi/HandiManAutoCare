package com.example.handimanautocare.data.firestore.dto

import com.google.firebase.Timestamp

data class UserDto(
val name: String = "",
val phone: String = "",
val email: String = "",
val avatarUrl: String? = null,
val createdAt: Timestamp? = null,
val updatedAt: Timestamp? = null
)