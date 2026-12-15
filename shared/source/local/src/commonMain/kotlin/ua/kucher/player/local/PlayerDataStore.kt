package ua.kucher.player.local

import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.Flow

interface PlayerDataStore {

    companion object {
        val colorThemeKey = intPreferencesKey("color_theme")
    }

    fun getColorTheme(): Flow<Int>

    suspend fun setColorTheme(color: Int)

}