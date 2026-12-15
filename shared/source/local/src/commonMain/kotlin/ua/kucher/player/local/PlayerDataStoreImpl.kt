package ua.kucher.player.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.map

internal class PlayerDataStoreImpl(
    private val datastore: DataStore<Preferences>
) : PlayerDataStore {

    private companion object {
        val colorThemeKey = intPreferencesKey("color_theme")
    }

    override fun getColorTheme() = datastore.data.map { preferences ->
        preferences[colorThemeKey] ?: 0
    }

    override suspend fun setColorTheme(color: Int) {
        datastore.edit { preferences ->
            preferences[colorThemeKey] = color
        }
    }
}