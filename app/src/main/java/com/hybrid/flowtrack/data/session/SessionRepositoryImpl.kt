package com.hybrid.flowtrack.data.session

import com.hybrid.flowtrack.core.datastore.DataStoreManager
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.session.entities.Session
import com.hybrid.flowtrack.domain.session.entities.toDomain
import com.hybrid.flowtrack.domain.session.repositories.SessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SessionRepositoryImpl @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : SessionRepository {
    override suspend fun getSessionStates(): Flow<Session> {
        val result = dataStoreManager.getSessionState()
        return result.map { it.toDomain() }
    }

    override suspend fun updateSession(session: Session): Result<Unit> {
        return try {
            val data = session.toSessionPreference()
            dataStoreManager.updateSession(data)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }
}