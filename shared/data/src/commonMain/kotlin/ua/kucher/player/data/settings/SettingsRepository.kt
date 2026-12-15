package ua.kucher.player.data.settings

import kotlinx.coroutines.flow.Flow
import ua.kucher.player.entity.PlayerThemeVariant

interface SettingsRepository {

    fun getColorTheme(): Flow<PlayerThemeVariant>

    suspend fun setColorTheme(theme: PlayerThemeVariant): Result<Unit>

}