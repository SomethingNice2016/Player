package ua.kucher.player.setting

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import player.app.common.generated.resources.Res
import player.app.common.generated.resources.ic_cross
import player.app.common.generated.resources.setting_item_color_theme
import ua.kucher.player.entity.PlayerThemeVariant
import ua.kucher.player.theme.PlayerTheme
import ua.kucher.player.theme.components.items.ColorPaletteItem
import ua.kucher.player.theme.components.items.PlayerMenuIconButton


@Composable
internal fun ColorThemeDialog(
    showDialog: Boolean = false,
    currentTheme: PlayerThemeVariant = PlayerThemeVariant.MidnightBlue,
    onDismiss: () -> Unit = {},
    onThemeSelected: (PlayerThemeVariant) -> Unit = {}
) {
    if (showDialog) {
        Dialog(onDismissRequest = onDismiss) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = PlayerTheme.dimens.dimens8Px)
                    .clip(PlayerTheme.shapes.radius8Px)
                    .background(PlayerTheme.colorScheme.primaryBackground)
                    .padding(vertical = PlayerTheme.dimens.dimens16Px)
            ) {

                PlayerMenuIconButton(
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(end = PlayerTheme.dimens.dimens16Px),
                    buttonSize = PlayerTheme.dimens.dimens32Px,
                    imageVector = vectorResource(Res.drawable.ic_cross),
                    onClick = onDismiss
                )

                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(Res.string.setting_item_color_theme),
                    textAlign = TextAlign.Center,
                    color = PlayerTheme.colorScheme.primaryTextColor,
                    style = PlayerTheme.typography.mediumTitle,
                )

                Spacer(modifier = Modifier.height(PlayerTheme.dimens.dimens16Px))

                PlayerThemeVariant.entries.forEach { entry ->

                    val colors = entry.mainColors

                    val backgroundColor = if (currentTheme == entry)
                        PlayerTheme.colorScheme.rippleColor
                    else
                        Color.Transparent

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(backgroundColor)
                            .clickable(
                                onClick = {
                                    onThemeSelected(entry)
                                }
                            )
                            .padding(
                                vertical = PlayerTheme.dimens.dimens8Px,
                                horizontal = PlayerTheme.dimens.dimens16Px
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier.weight(1F),
                            text = stringResource(entry.displayNameRes),
                            color = PlayerTheme.colorScheme.primaryTextColor,
                            style = PlayerTheme.typography.mediumBody,
                        )
                        Spacer(modifier = Modifier.weight(1F))

                        ColorPaletteItem(
                            first = colors.first,
                            second = colors.second,
                            third = colors.third
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun ColorThemeDialogPreview() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PlayerTheme.colorScheme.primaryBackground)
    ) {
        ColorThemeDialog(
            showDialog = true,
            currentTheme = PlayerThemeVariant.MidnightBlue,
            onThemeSelected = {},
            onDismiss = {}
        )
    }
}