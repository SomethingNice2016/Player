package ua.kucher.player.setting

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import player.app.common.generated.resources.Res
import player.app.common.generated.resources.ic_about
import player.app.common.generated.resources.ic_github
import player.app.common.generated.resources.ic_star
import player.app.common.generated.resources.ic_theme
import player.app.common.generated.resources.setting_item_about
import player.app.common.generated.resources.setting_item_color_theme
import player.app.common.generated.resources.setting_item_rate_app
import player.app.common.generated.resources.setting_item_source_code
import player.app.common.generated.resources.setting_label
import ua.kucher.player.theme.PlayerTheme
import ua.kucher.player.theme.components.PlayerTopAppBar
import ua.kucher.player.theme.components.PlayerTopAppBarDefaults
import ua.kucher.player.theme.components.items.ColorPaletteItem
import ua.kucher.player.theme.extensions.BottomNavSpacer

@Composable
internal fun SettingScreen(
    uiState: SettingUiState,
    onRateAppClick: () -> Unit,
    onSourceCodeClick: () -> Unit,
    onAboutClick: () -> Unit,
    onThemeClick: () -> Unit
) {

    val scrollBehavior = PlayerTopAppBarDefaults.scrollBehavior()

    val colors = uiState.theme.mainColors

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        contentWindowInsets = WindowInsets(0),
        containerColor = PlayerTheme.colorScheme.primaryBackground,
        topBar = {
            PlayerTopAppBar(
                modifier = Modifier.fillMaxWidth(),
                titleRes = Res.string.setting_label,
                navigationIcon = {},
                showDivider = { false },
                scrollBehavior = scrollBehavior
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            SettingItem(
                text = stringResource(Res.string.setting_item_rate_app),
                painter = painterResource(Res.drawable.ic_star),
                onClick = onRateAppClick
            )
            SettingItem(
                text = stringResource(Res.string.setting_item_source_code),
                painter = painterResource(Res.drawable.ic_github),
                onClick = onSourceCodeClick
            )
            SettingItem(
                text = stringResource(Res.string.setting_item_color_theme),
                painter = painterResource(Res.drawable.ic_theme),
                onClick = onThemeClick,
                rightContent = {
                    ColorPaletteItem(
                        first = colors.first,
                        second = colors.second,
                        third = colors.third
                    )
                }
            )
            SettingItem(
                text = stringResource(Res.string.setting_item_about),
                painter = painterResource(Res.drawable.ic_about),
                onClick = onAboutClick
            )
            BottomNavSpacer()
        }
    }
}

@Composable
private fun SettingItem(
    text: String,
    painter: Painter,
    onClick: () -> Unit,
    rightContent: @Composable () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(
                vertical = PlayerTheme.dimens.dimens8Px,
                horizontal = PlayerTheme.dimens.dimens16Px
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier.size(PlayerTheme.dimens.settingItemSize),
            painter = painter,
            contentDescription = text,
            colorFilter = ColorFilter.tint(PlayerTheme.colorScheme.iconsMain)
        )
        Spacer(modifier = Modifier.width(PlayerTheme.dimens.dimens16Px))
        Text(
            modifier = Modifier.weight(1F),
            text = text,
            color = PlayerTheme.colorScheme.primaryTextColor,
            fontStyle = PlayerTheme.typography.h5.fontStyle,
        )
        Spacer(modifier = Modifier.weight(1F))
        rightContent()
    }
}


@Preview
@Composable
private fun SettingScreenPreview() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PlayerTheme.colorScheme.primaryBackground)
    ) {
        SettingScreen(
            uiState = SettingUiState(),
            onRateAppClick = {},
            onSourceCodeClick = {},
            onAboutClick = {},
            onThemeClick = {}
        )
    }
}