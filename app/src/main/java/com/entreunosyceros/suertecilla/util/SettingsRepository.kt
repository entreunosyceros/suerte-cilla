package com.entreunosyceros.suertecilla.util

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsRepository(private val context: Context) {

    private object Keys {
        val removeDrawn = booleanPreferencesKey("remove_drawn")
        val darkTheme = booleanPreferencesKey("dark_theme")
        val rangeFrom = intPreferencesKey("range_from")
        val rangeTo = intPreferencesKey("range_to")
    }

    val removeDrawn: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.removeDrawn] ?: false
    }

    val darkTheme: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.darkTheme] ?: true
    }

    val rangeFrom: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[Keys.rangeFrom] ?: 1
    }

    val rangeTo: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[Keys.rangeTo] ?: 90
    }

    suspend fun setRemoveDrawn(value: Boolean) {
        context.dataStore.edit { it[Keys.removeDrawn] = value }
    }

    suspend fun setDarkTheme(value: Boolean) {
        context.dataStore.edit { it[Keys.darkTheme] = value }
    }

    suspend fun setRange(from: Int, to: Int) {
        context.dataStore.edit {
            it[Keys.rangeFrom] = from
            it[Keys.rangeTo] = to
        }
    }
}
