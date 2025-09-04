package com.example.handimanautocare.data.repo

import com.example.handimanautocare.data.firestore.source.FirestoreUsersDataSource
import com.example.handimanautocare.domain.entities.UserProfile
import com.example.handimanautocare.domain.repo.UsersRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UsersRepositoryImpl @Inject constructor(
    private val ds: FirestoreUsersDataSource
) : UsersRepository {
    override fun currentUserFlow(): Flow<UserProfile?> = ds.currentUserFlow()
    override suspend fun ensureProfileFromAuth() = ds.ensureProfileFromAuth()
}
