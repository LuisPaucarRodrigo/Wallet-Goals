package com.hybrid.flowtrack.domain.app.setting.usecase

import com.hybrid.flowtrack.domain.app.setting.entities.Profile
import com.hybrid.flowtrack.domain.app.setting.repositories.ProfileRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(): Flow<Profile?>{
        return withContext(Dispatchers.IO) {
            profileRepository.getProfile()
        }
    }
}