package com.hybrid.flowtrack.domain.app.setting.usecase

import com.hybrid.flowtrack.domain.app.setting.entities.UserSettings
import com.hybrid.flowtrack.domain.app.setting.repositories.SettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetSettingsUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke():Flow<UserSettings>{
        return settingsRepository.getSettings().flowOn(Dispatchers.IO)
    }
}