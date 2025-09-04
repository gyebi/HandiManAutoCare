package com.example.handimanautocare.domain.usecase

import com.example.handimanautocare.domain.repo.UsersRepository

class GetCurrentUserProfileFlowUseCase(private val repo: UsersRepository) {
    operator fun invoke() = repo.currentUserFlow()
}
