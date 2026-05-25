package com.hybrid.flowtrack.domain.app.setting.usecase

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.setting.entities.UserSettings
import com.hybrid.flowtrack.domain.app.setting.repositories.SettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UpdateSettingsUseCase @Inject constructor (
    private val settingsRepository: SettingsRepository
){
    suspend operator fun invoke(settings: UserSettings): Result<Unit>{
        return withContext(Dispatchers.IO) { settingsRepository.updateSettings(settings) }
    }
}