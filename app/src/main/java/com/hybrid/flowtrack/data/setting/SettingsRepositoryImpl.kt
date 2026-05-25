package com.hybrid.flowtrack.data.setting

import com.hybrid.flowtrack.core.datastore.DataStoreManager
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.app.setting.entities.UserSettings
import com.hybrid.flowtrack.domain.app.setting.entities.toUserSetting
import com.hybrid.flowtrack.domain.app.setting.repositories.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.lang.Exception
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val dataStoreManager: DataStoreManager
): SettingsRepository {

    override suspend fun updateSettings(settings: UserSettings): Result<Unit> {
        return try {
            val setting = settings.toSettingPreference()
            dataStoreManager.updateSettings(setting)
            Result.Success(Unit)
        } catch (e: Exception){
            Result.Error(e.message ?: "Unknown error")
        }
    }

    override fun getSettings(): Flow<UserSettings> {
        val result = dataStoreManager.getSettings().map { it.toUserSetting() }
        return result
    }
}