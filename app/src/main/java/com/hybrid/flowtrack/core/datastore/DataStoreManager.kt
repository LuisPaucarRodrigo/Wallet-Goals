package com.hybrid.flowtrack.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.hybrid.flowtrack.data.session.SessionPreference
import com.hybrid.flowtrack.data.setting.SettingPreference
import com.hybrid.flowtrack.domain.app.setting.entities.toTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DataStoreManager @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    fun getSettings(): Flow<SettingPreference> {
        return dataStore.data.map { prefs ->
            SettingPreference(
                theme = prefs[DataStoreKeys.theme].toTheme()
            )
        }
    }

    suspend fun updateSettings(settings: SettingPreference):Unit{
        dataStore.edit { prefs ->
            prefs[DataStoreKeys.theme] = settings.theme.toString()
        }
        return Unit
    }

    fun getSessionState(): Flow<SessionPreference> {
        return dataStore.data.map { prefs ->
            SessionPreference(
                isLoggedIn = if (prefs[DataStoreKeys.isLoggedIn] == null || prefs[DataStoreKeys.isLoggedIn] == false) false else true,
                hasAccount = if (prefs[DataStoreKeys.hasAccount] == null || prefs[DataStoreKeys.hasAccount] == false) false else true
            )
        }
    }

    suspend fun updateSession(session: SessionPreference):Unit{
        dataStore.edit { prefs ->
            prefs[DataStoreKeys.hasAccount] = session.hasAccount
            prefs[DataStoreKeys.isLoggedIn] = session.isLoggedIn
        }
        return Unit
    }
}