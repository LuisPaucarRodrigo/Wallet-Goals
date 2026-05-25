package com.hybrid.flowtrack.domain.app.setting.repositories

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.setting.entities.UserSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository{
    suspend fun updateSettings(settings: UserSettings): Result<Unit>
    fun getSettings(): Flow<UserSettings>
}