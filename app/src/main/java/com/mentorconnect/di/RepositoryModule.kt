package com.mentorconnect.di

import com.mentorconnect.data.repository.AuthRepositoryImpl
import com.mentorconnect.data.repository.BookingRepositoryImpl
import com.mentorconnect.data.repository.ChatRepositoryImpl
import com.mentorconnect.data.repository.UserRepositoryImpl
import com.mentorconnect.domain.repository.AuthRepository
import com.mentorconnect.domain.repository.BookingRepository
import com.mentorconnect.domain.repository.ChatRepository
import com.mentorconnect.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository

    @Binds
    @Singleton
    abstract fun bindBookingRepository(impl: BookingRepositoryImpl): BookingRepository

    @Binds
    @Singleton
    abstract fun bindChatRepository(impl: ChatRepositoryImpl): ChatRepository
}
