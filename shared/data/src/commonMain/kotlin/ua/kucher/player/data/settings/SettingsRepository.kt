package ua.kucher.player.data.settings

import kotlinx.coroutines.flow.Flow
import ua.kucher.player.entity.PlayerColorTheme

interface SettingsRepository {

    fun getColorTheme(): Flow<PlayerColorTheme>

    suspend fun setColorTheme(theme: PlayerColorTheme): Result<Unit>

}