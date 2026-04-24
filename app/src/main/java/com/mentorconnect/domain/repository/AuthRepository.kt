package com.mentorconnect.domain.repository

import com.mentorconnect.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for authentication operations.
 */
interface AuthRepository {
    val currentUserId: String?
    val isLoggedIn: Boolean

    suspend fun signIn(email: String, password: String): Result<User>
    suspend fun signUp(email: String, password: String, displayName: String): Result<User>
    suspend fun signOut()
    suspend fun getCurrentUser(): User?
    fun observeAuthState(): Flow<Boolean>
}
