package com.hybrid.flowtrack.data.setting.profile

import com.hybrid.flowtrack.core.room.dao.ProfileDao
import com.hybrid.flowtrack.core.room.entities.profile.toProfile
import com.hybrid.flowtrack.core.room.entities.profile.toProfileEntity
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.setting.entities.Profile
import com.hybrid.flowtrack.domain.app.setting.repositories.ProfileRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val profileDao: ProfileDao
) : ProfileRepository {
    override fun getProfile(): Flow<Profile?> {
        return profileDao.getProfile().map { it?.toProfile() }.flowOn(Dispatchers.IO)
    }

    override suspend fun updateProfile(profile: Profile): Result<Unit> {
        return try {
            val data = profile.toProfileEntity()
            profileDao.updateProfile(profile = data)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }

    }
}