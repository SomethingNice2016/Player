package ua.kucher.player

import androidx.compose.runtime.Immutable
import ua.kucher.player.entity.PlayerColorTheme

@Immutable
data class AppUiState(
    val theme: PlayerColorTheme = PlayerColorTheme.MidnightBlue
)
