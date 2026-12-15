package ua.kucher.player.local.settings

import kotlinx.coroutines.flow.Flow
import ua.kucher.player.entity.PlayerColorTheme

interface SettingsLocalSource {

    fun getColorTheme(): Flow<PlayerColorTheme>

    suspend fun setColorTheme(color: Int): Result<Unit>

}