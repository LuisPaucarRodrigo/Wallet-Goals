package com.hybrid.flowtrack.domain.app.setting.repositories

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.setting.entities.Profile
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun getProfile(): Flow<Profile?>
    suspend fun updateProfile(profile: Profile): Result<Unit>
}