package ua.kucher.player.setting

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.jetbrains.compose.resources.stringResource
import player.app.common.generated.resources.Res
import player.app.common.generated.resources.github_url
import ua.kucher.player.navigation.AppRouter
import ua.kucher.player.openUrl

@Composable
internal fun SettingRoute(
    router: AppRouter,
    viewModel: SettingViewModel
) {

    val githubUrl = stringResource(Res.string.github_url)

    val uiState by viewModel.uiState.collectAsState()

    var showColorDialog by remember {
        mutableStateOf(false)
    }

    SettingScreen(
        uiState = uiState,
        onRateAppClick = {
            println("Rate app click")
        },
        onSourceCodeClick = {
            openUrl(githubUrl)
        },
        onAboutClick = {
            println("About click")
        },
        onThemeClick = {
            showColorDialog = true
        }
    )

    ColorThemeDialog(
        showDialog = showColorDialog,
        currentTheme = uiState.theme,
        onDismiss = { showColorDialog = false },
        onThemeSelected = { theme ->
            viewModel.setTheme(theme)
            showColorDialog = false
        }
    )

}