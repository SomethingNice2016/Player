package ua.kucher.player.local.settings

import kotlinx.coroutines.flow.Flow
import ua.kucher.player.entity.PlayerThemeVariant

interface SettingsLocalSource {

    fun getColorTheme(): Flow<PlayerThemeVariant>

    suspend fun setColorTheme(color: Int): Result<Unit>

}