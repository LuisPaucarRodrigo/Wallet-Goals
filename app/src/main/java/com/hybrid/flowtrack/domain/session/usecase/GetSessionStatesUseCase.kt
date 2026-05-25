package com.hybrid.flowtrack.domain.session.usecase

import com.hybrid.flowtrack.domain.session.entities.Session
import com.hybrid.flowtrack.domain.session.repositories.SessionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetSessionStatesUseCase @Inject constructor(
    private val sessionRepository: SessionRepository
) {
    suspend operator fun invoke(): Flow<Session>{
        return sessionRepository.getSessionStates().flowOn(Dispatchers.IO)
    }
}