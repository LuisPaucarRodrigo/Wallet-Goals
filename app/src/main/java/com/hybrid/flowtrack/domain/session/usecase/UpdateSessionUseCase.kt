package com.hybrid.flowtrack.domain.session.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.session.entities.Session
import com.hybrid.flowtrack.domain.session.repositories.SessionRepository
import javax.inject.Inject

class UpdateSessionUseCase @Inject constructor(
    private val sessionRepository: SessionRepository
) {
    suspend operator fun invoke(session: Session): Result<Unit>{
        return sessionRepository.updateSession(session)
    }
}