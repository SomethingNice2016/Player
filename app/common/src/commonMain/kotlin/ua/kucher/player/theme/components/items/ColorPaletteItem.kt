package ua.kucher.player.theme.components.items

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import ua.kucher.player.theme.PlayerTheme
import ua.kucher.player.theme.color.PlayerPaletteTokens


@Composable
internal fun ColorPaletteItem(
    modifier: Modifier = Modifier,
    first: Color,
    second: Color,
    third: Color
) {
    Row(modifier = modifier) {
        Box(
            modifier = Modifier
                .size(PlayerTheme.dimens.dimens16Px)
                .clip(CircleShape)
                .border(
                    width = PlayerTheme.dimens.dimens1Px,
                    color = PlayerTheme.colorScheme.borderMain,
                    shape = CircleShape
                )
                .background(first)
        )
        Spacer(modifier = Modifier.width(PlayerTheme.dimens.dimens4Px))
        Box(
            modifier = Modifier
                .size(PlayerTheme.dimens.dimens16Px)
                .clip(CircleShape)
                .border(
                    width = PlayerTheme.dimens.dimens1Px,
                    color = PlayerTheme.colorScheme.borderMain,
                    shape = CircleShape
                )
                .background(second)
        )
        Spacer(modifier = Modifier.width(PlayerTheme.dimens.dimens4Px))
        Box(
            modifier = Modifier
                .size(PlayerTheme.dimens.dimens16Px)
                .clip(CircleShape)
                .border(
                    width = PlayerTheme.dimens.dimens1Px,
                    color = PlayerTheme.colorScheme.borderMain,
                    shape = CircleShape
                )
                .background(third)
        )
    }
}

@Preview
@Composable
private fun ColorPaletteItemPreview() {
    ColorPaletteItem(
        first = PlayerPaletteTokens.EmeraldGreenSurface,
        second = PlayerPaletteTokens.EmeraldGreen,
        third = PlayerPaletteTokens.LightEmerald
    )
}