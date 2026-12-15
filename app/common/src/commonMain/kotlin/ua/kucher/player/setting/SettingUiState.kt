package ua.kucher.player.setting

import androidx.compose.runtime.Immutable
import ua.kucher.player.entity.PlayerColorTheme

@Immutable
data class SettingUiState(
    val theme: PlayerColorTheme = PlayerColorTheme.MidnightBlue
)
