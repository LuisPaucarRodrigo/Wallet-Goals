package com.hybrid.flowtrack.domain.auth.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.auth.entities.ChangePassword
import com.hybrid.flowtrack.domain.auth.repositories.AuthRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UpdatePasswordUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(changePassword: ChangePassword): Result<Unit> {
        return withContext(Dispatchers.IO) {
            authRepository.updatePassword(changePassword)
        }
    }
}