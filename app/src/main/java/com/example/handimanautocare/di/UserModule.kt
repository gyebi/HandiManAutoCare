package com.example.handimanautocare.di

import com.example.handimanautocare.data.firestore.source.FirestoreUsersDataSource
import com.example.handimanautocare.data.repo.UsersRepositoryImpl
import com.example.handimanautocare.domain.repo.UsersRepository
import com.example.handimanautocare.domain.usecase.EnsureProfileDocUseCase
import com.example.handimanautocare.domain.usecase.GetCurrentUserProfileFlowUseCase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserProvidesModule {
    @Provides @Singleton fun provideFirestore(): FirebaseFirestore = FirebaseFirestore.getInstance()
    @Provides @Singleton fun provideAuth(): FirebaseAuth = FirebaseAuth.getInstance()
    @Provides @Singleton fun provideUsersDs(
        db: FirebaseFirestore, auth: FirebaseAuth
    ) = FirestoreUsersDataSource(db, auth)

    @Provides fun provideGetCurrentUser(repo: UsersRepository) =
        GetCurrentUserProfileFlowUseCase(repo)

    @Provides fun provideEnsureProfile(repo: UsersRepository) =
        EnsureProfileDocUseCase(repo)
}

@Module
@InstallIn(SingletonComponent::class)
abstract class UserBindsModule {
    @Binds @Singleton
    abstract fun bindUsersRepository(impl: UsersRepositoryImpl): UsersRepository
}
