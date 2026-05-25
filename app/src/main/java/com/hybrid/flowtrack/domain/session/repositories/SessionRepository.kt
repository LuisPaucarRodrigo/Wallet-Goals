package com.hybrid.flowtrack.domain.session.repositories

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.session.entities.Session
import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    suspend fun getSessionStates(): Flow<Session>
    suspend fun updateSession(session:Session): Result<Unit>
}