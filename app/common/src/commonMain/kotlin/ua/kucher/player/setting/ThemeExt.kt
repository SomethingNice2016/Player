package ua.kucher.player.setting

import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.StringResource
import player.app.common.generated.resources.Res
import player.app.common.generated.resources.theme_crimson_night
import player.app.common.generated.resources.theme_emerald_night
import player.app.common.generated.resources.theme_midnight_blue
import ua.kucher.player.entity.PlayerColorTheme
import ua.kucher.player.theme.color.PlayerPaletteTokens


internal val PlayerColorTheme.displayNameRes: StringResource
    get() = when (this) {
        PlayerColorTheme.MidnightBlue -> Res.string.theme_midnight_blue
        PlayerColorTheme.CrimsonNight -> Res.string.theme_crimson_night
        PlayerColorTheme.EmeraldNight -> Res.string.theme_emerald_night
    }

internal val PlayerColorTheme.mainColors: Triple<Color, Color, Color>
    get() {
        val firstColor: Color
        val secondColor: Color
        val lastColor: Color
        when (this) {
            PlayerColorTheme.MidnightBlue -> {
                lastColor = PlayerPaletteTokens.MidnightBlueSurface
                secondColor = PlayerPaletteTokens.MidnightBlue
                firstColor = PlayerPaletteTokens.RoyalPurple
            }

            PlayerColorTheme.CrimsonNight -> {
                lastColor = PlayerPaletteTokens.CrimsonRedSurface
                secondColor = PlayerPaletteTokens.CrimsonRed
                firstColor = PlayerPaletteTokens.LightCrimson
            }

            PlayerColorTheme.EmeraldNight -> {
                lastColor = PlayerPaletteTokens.EmeraldGreenSurface
                secondColor = PlayerPaletteTokens.EmeraldGreen
                firstColor = PlayerPaletteTokens.LightEmerald
            }
        }
        return Triple(
            first = firstColor,
            second = secondColor,
            third = lastColor
        )
    }