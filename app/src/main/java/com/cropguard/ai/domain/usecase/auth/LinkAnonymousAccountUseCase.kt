package com.cropguard.ai.domain.usecase.auth

import com.cropguard.ai.domain.model.User
import com.cropguard.ai.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for linking an anonymous guest account to a permanent email/password account.
 */
class LinkAnonymousAccountUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): User {
        return authRepository.linkAnonymousAccount(email, password)
    }
}
