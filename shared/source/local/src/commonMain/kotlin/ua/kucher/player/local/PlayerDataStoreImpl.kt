package ua.kucher.player.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.map

internal class PlayerDataStoreImpl(
    private val datastore: DataStore<Preferences>
) : PlayerDataStore {

    override fun getColorTheme() = datastore.data.map { preferences ->
        preferences[PlayerDataStore.colorThemeKey] ?: 0
    }

    override suspend fun setColorTheme(color: Int) {
        datastore.edit { preferences ->
            preferences[PlayerDataStore.colorThemeKey] = color
        }
    }
}