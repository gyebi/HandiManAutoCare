package com.example.handimanautocare.domain.entities

//domain/entity/UserProfile
data class UserProfile(
    val uid: String,
    val name: String,
    val phone: String,
    val email: String,
    val createdAtMs: Long,
    val avatarUrl: String? = null            // ← NEW
)



// domain/entity/Car.kt
data class Car(
    val carNumber: String,            // display plate
    val carNumberKey: String,         // normalized plate (PK in Firestore)
    val make: String,
    val model: String,
    val year: Int?,
    val color: String,
    val vin: String?,
    val createdAtMs: Long,
    val updatedAtMs: Long
)

// domain/entity/ServiceRecord.kt
data class ServiceRecord(
    val id: String,
    val carNumberKey: String,
    val type: String,
    val dueDateMs: Long,
    val status: ServiceStatus,        // SCHEDULED, COMPLETED, CANCELLED
    val notes: String?,
    val odometer: Int?,
    val createdAtMs: Long,
    val updatedAtMs: Long
)

enum class ServiceStatus { SCHEDULED, COMPLETED, CANCELLED }

// domain/entity/Payment.kt
data class Payment(
    val id: String,
    val carNumberKey: String,
    val description: String,
    val amount: Double,
    val currency: String,
    val method: String,               // "card", "cash", "bank"
    val reference: String,
    val status: String,               // "paid" | "refunded" | "failed"
    val paidAtMs: Long
)

// domain/entity/Bill.kt
data class Bill(
    val id: String,
    val carNumberKey: String,
    val description: String,
    val amountDue: Double,
    val dueDateMs: Long,
    val status: String                // "open" | "overdue" | "paid"
)
