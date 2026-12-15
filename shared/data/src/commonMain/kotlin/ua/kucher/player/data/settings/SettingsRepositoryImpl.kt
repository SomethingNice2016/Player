package ua.kucher.player.data.settings

import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import ua.kucher.player.core.common.coroutines.dispather.DispatcherProvider
import ua.kucher.player.entity.PlayerColorTheme
import ua.kucher.player.local.settings.SettingsLocalSource

internal class SettingsRepositoryImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val settingsLocalSource: SettingsLocalSource
) : SettingsRepository {

    override fun getColorTheme() = settingsLocalSource.getColorTheme()
        .flowOn(dispatcherProvider.io)

    override suspend fun setColorTheme(theme: PlayerColorTheme) =
        withContext(dispatcherProvider.io) {
            settingsLocalSource.setColorTheme(theme.ordinal)
        }
}