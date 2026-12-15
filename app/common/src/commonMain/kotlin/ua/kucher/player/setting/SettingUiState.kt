package ua.kucher.player.setting

import androidx.compose.runtime.Immutable
import ua.kucher.player.entity.PlayerThemeVariant

@Immutable
data class SettingUiState(
    val theme: PlayerThemeVariant = PlayerThemeVariant.MidnightBlue
)
