package com.hybrid.flowtrack.domain.auth.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.auth.entities.Auth
import com.hybrid.flowtrack.domain.auth.repositories.AuthRepository
import com.hybrid.flowtrack.domain.session.entities.Session
import com.hybrid.flowtrack.domain.session.repositories.SessionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class VerifyAuthUseCase @Inject constructor(
    private val authRepository: AuthRepository,
    private val sessionRepository: SessionRepository
) {
    suspend operator fun invoke(auth: Auth): Result<Unit>{
        val result = withContext(Dispatchers.IO) {
            val response = authRepository.verifyAuth(auth)
            when(response){
                is Result.Error -> Result.Error(response.errorMessage)
                is Result.Success -> {
                    val session = Session( isLoggedIn = true, hasAccount = true )
                    val sessionResult = sessionRepository.updateSession(session)
                    when(sessionResult){
                        is Result.Error -> Result.Error(sessionResult.errorMessage)
                        is Result.Success -> Result.Success(Unit)
                    }
                }
            }
        }
        return result
    }
}