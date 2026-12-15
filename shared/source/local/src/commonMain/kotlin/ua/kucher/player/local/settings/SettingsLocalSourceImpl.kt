package ua.kucher.player.local.settings

import kotlinx.coroutines.flow.map
import ua.kucher.player.entity.PlayerColorTheme
import ua.kucher.player.local.PlayerDataStore

internal class SettingsLocalSourceImpl(
    private val dataStore: PlayerDataStore
) : SettingsLocalSource {

    override fun getColorTheme() = dataStore.getColorTheme().map { color ->
        PlayerColorTheme.fromOrdinalOrDefault(color)
    }

    override suspend fun setColorTheme(color: Int) = runCatching {
        dataStore.setColorTheme(color)
    }

}