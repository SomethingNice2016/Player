package ua.kucher.player

import androidx.compose.runtime.Immutable
import ua.kucher.player.entity.PlayerThemeVariant

@Immutable
data class AppUiState(
    val theme: PlayerThemeVariant = PlayerThemeVariant.MidnightBlue
)
