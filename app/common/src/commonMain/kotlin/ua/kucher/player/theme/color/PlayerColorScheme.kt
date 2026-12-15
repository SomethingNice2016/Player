package ua.kucher.player.theme.color

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class PlayerColorScheme(
    val primaryBackground: Color,
    val secondaryBackground: Color,
    val seekbarProgressColor: Color,
    val seekbarColor: Color,
    val menuEnableButton: Color,
    val menuDisableButton: Color,
    val favoriteEnableButton: Color,
    val primaryTextColor: Color,
    val secondaryTextColor: Color,
    val rippleColor: Color,
    val borderMain: Color,
    val iconsMain: Color
)

internal fun playerMidnightBlueColorScheme() = PlayerColorScheme(
    primaryBackground = PlayerPaletteTokens.MidnightBlueSurface,
    secondaryBackground = PlayerPaletteTokens.MidnightBlue,
    seekbarProgressColor = PlayerPaletteTokens.White,
    seekbarColor = PlayerPaletteTokens.White.copy(alpha = 0.5F),
    menuEnableButton = PlayerPaletteTokens.RoyalPurple,
    menuDisableButton = PlayerPaletteTokens.MediumGray,
    favoriteEnableButton = PlayerPaletteTokens.BrightRed,
    primaryTextColor = PlayerPaletteTokens.White,
    secondaryTextColor = PlayerPaletteTokens.MediumGray,
    rippleColor = PlayerPaletteTokens.RoyalPurple.copy(alpha = 0.15F),
    borderMain = PlayerPaletteTokens.White.copy(alpha = 0.25F),
    iconsMain = PlayerPaletteTokens.White
)

internal fun playerCrimsonNightColorScheme() = PlayerColorScheme(
    primaryBackground = PlayerPaletteTokens.CrimsonRedSurface,
    secondaryBackground = PlayerPaletteTokens.CrimsonRed,
    seekbarProgressColor = PlayerPaletteTokens.White,
    seekbarColor = PlayerPaletteTokens.White.copy(alpha = 0.5F),
    menuEnableButton = PlayerPaletteTokens.CrimsonAccent,
    menuDisableButton = PlayerPaletteTokens.MediumGray,
    favoriteEnableButton = PlayerPaletteTokens.BrightRed,
    primaryTextColor = PlayerPaletteTokens.White,
    secondaryTextColor = PlayerPaletteTokens.MediumGray,
    rippleColor = PlayerPaletteTokens.CrimsonAccent.copy(alpha = 0.15F),
    borderMain = PlayerPaletteTokens.White.copy(alpha = 0.25F),
    iconsMain = PlayerPaletteTokens.White
)

internal fun playerEmeraldNightColorScheme() = PlayerColorScheme(
    primaryBackground = PlayerPaletteTokens.EmeraldGreenSurface,
    secondaryBackground = PlayerPaletteTokens.EmeraldGreen,
    seekbarProgressColor = PlayerPaletteTokens.White,
    seekbarColor = PlayerPaletteTokens.White.copy(alpha = 0.5F),
    menuEnableButton = PlayerPaletteTokens.EmeraldAccent,
    menuDisableButton = PlayerPaletteTokens.MediumGray,
    favoriteEnableButton = PlayerPaletteTokens.BrightRed,
    primaryTextColor = PlayerPaletteTokens.White,
    secondaryTextColor = PlayerPaletteTokens.MediumGray,
    rippleColor = PlayerPaletteTokens.EmeraldAccent.copy(alpha = 0.15F),
    borderMain = PlayerPaletteTokens.White.copy(alpha = 0.25F),
    iconsMain = PlayerPaletteTokens.White
)

internal val LocalPlayerColorScheme = staticCompositionLocalOf {
    playerMidnightBlueColorScheme()
}
