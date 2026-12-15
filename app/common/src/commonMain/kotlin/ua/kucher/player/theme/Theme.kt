package ua.kucher.player.theme

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import ua.kucher.player.entity.PlayerThemeVariant
import ua.kucher.player.theme.color.LocalPlayerColorScheme
import ua.kucher.player.theme.color.PlayerColorScheme
import ua.kucher.player.theme.color.playerCrimsonNightColorScheme
import ua.kucher.player.theme.color.playerEmeraldNightColorScheme
import ua.kucher.player.theme.color.playerMidnightBlueColorScheme
import ua.kucher.player.theme.typograpgy.LocalPlayerTypography
import ua.kucher.player.theme.typograpgy.PlayerTypography
import ua.kucher.player.theme.typograpgy.playerTypography

@Composable
internal fun PlayerTheme(
    theme: PlayerThemeVariant,
    content: @Composable () -> Unit
) {

    val colorScheme = remember(theme) {
        when (theme) {
            PlayerThemeVariant.MidnightBlue -> playerMidnightBlueColorScheme()
            PlayerThemeVariant.CrimsonNight -> playerCrimsonNightColorScheme()
            PlayerThemeVariant.EmeraldNight -> playerEmeraldNightColorScheme()
        }
    }

    CompositionLocalProvider(
        LocalPlayerTypography provides playerTypography,
        LocalPlayerColorScheme provides colorScheme,
        LocalPlayerThemeVariant provides theme,
        LocalIndication provides ripple(
            bounded = true,
            color = colorScheme.rippleColor
        ),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = PlayerTheme.colorScheme.primaryBackground)
        ) {
            content.invoke()
        }
    }
}

object PlayerTheme {
    val colorScheme: PlayerColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalPlayerColorScheme.current

    val shapes: PlayerShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalPlayerShapes.current

    val typography: PlayerTypography
        @Composable
        get() = LocalPlayerTypography.current

    val dimens: PlayerDimens
        @Composable
        @ReadOnlyComposable
        get() = LocalPlayerDimens.current

    val themeVariant: PlayerThemeVariant
        @Composable
        @ReadOnlyComposable
        get() = LocalPlayerThemeVariant.current
}

