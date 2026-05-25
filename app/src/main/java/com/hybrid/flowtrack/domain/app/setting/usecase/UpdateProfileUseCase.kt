package com.hybrid.flowtrack.domain.app.setting.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.setting.entities.Profile
import com.hybrid.flowtrack.domain.app.setting.repositories.ProfileRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UpdateProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(profile: Profile): Result<Unit>{
        return withContext(Dispatchers.IO) {
            profileRepository.updateProfile(profile)
        }
    }
}