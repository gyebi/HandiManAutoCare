package com.example.handimanautocare.domain.usecase

import com.example.handimanautocare.domain.repo.UsersRepository

class EnsureProfileDocUseCase(private val repo: UsersRepository) {
    suspend operator fun invoke() = repo.ensureProfileFromAuth()
}