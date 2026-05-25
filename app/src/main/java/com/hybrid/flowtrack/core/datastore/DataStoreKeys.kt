package com.hybrid.flowtrack.core.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object DataStoreKeys{
    val theme = stringPreferencesKey("theme")
    val language = stringPreferencesKey("language")
    val hasAccount = booleanPreferencesKey("hasAccount")
    val isLoggedIn = booleanPreferencesKey("isLoggedIn")
    val profileId = longPreferencesKey("profileId")
}