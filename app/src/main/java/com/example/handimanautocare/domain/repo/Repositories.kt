package com.example.handimanautocare.domain.repo

import com.example.handimanautocare.domain.entities.UserProfile
import kotlinx.coroutines.flow.Flow


// domain/repo/UsersRepository.kt

interface UsersRepository {
    fun currentUserFlow(): Flow<List<UserProfile>>
    suspend fun ensureProfileFromAuth()
    fun setAvatar(string: kotlin.String, bytes: kotlin.ByteArray): kotlin.Any

}

/*

// domain/repo/CarRepository.kt
interface CarRepository {
    suspend fun upsert(car: Car): Result<Unit>
    fun carsFlow(): kotlinx.coroutines.flow.Flow<List<Car>>
    suspend fun get(carNumberKey: String): Result<Car?>
}

// domain/repo/ServiceRepository.kt
interface ServiceRepository {
    suspend fun add(carNumberKey: String, record: ServiceRecord): Result<Unit>
    fun servicesForCarFlow(carNumberKey: String): kotlinx.coroutines.flow.Flow<List<ServiceRecord>>
    fun upcomingWithinDaysFlow(days: Int): kotlinx.coroutines.flow.Flow<List<ServiceRecord>>
    suspend fun setStatus(carNumberKey: String, serviceId: String, status: ServiceStatus): Result<Unit>
}

// domain/repo/PaymentsRepository.kt
interface PaymentsRepository {
    fun paymentsPaged(limit: Int): kotlinx.coroutines.flow.Flow<List<Payment>>
    fun outstandingBillsFlow(): kotlinx.coroutines.flow.Flow<List<Bill>>
    suspend fun payBill(billId: String, method: String): Result<Unit>
}



 */