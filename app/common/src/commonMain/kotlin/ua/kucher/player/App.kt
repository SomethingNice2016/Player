package ua.kucher.player

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.koin.compose.viewmodel.koinViewModel
import ua.kucher.player.core.ui.backhandler.PlatformBackHandler
import ua.kucher.player.musicplayer.MusicPlayerRoute
import ua.kucher.player.musicplayer.MusicPlayerViewModel
import ua.kucher.player.navigation.AppRoute
import ua.kucher.player.navigation.AppRouter
import ua.kucher.player.navigation.PlayerNavDisplay
import ua.kucher.player.navigation.menuItems
import ua.kucher.player.navigation.rememberRouter
import ua.kucher.player.theme.PlayerTheme
import ua.kucher.player.theme.components.bottombar.BottomBar
import ua.kucher.player.theme.extensions.rememberMiniPlayerPadding

@Composable
fun App() {

    val playerViewModel: MusicPlayerViewModel = koinViewModel()

    val appViewModel: AppViewModel = koinViewModel()

    val appUiState by appViewModel.uiState.collectAsState()

    val router: AppRouter = rememberRouter {
        AppRoute.Home()
    }

    PlayerTheme(theme = appUiState.theme) {

        var playerExpanded by remember {
            mutableStateOf(false)
        }

        PlatformBackHandler(!playerExpanded) {
            router.navigateBack()
        }

        val playerPadding = rememberMiniPlayerPadding()

        LaunchedEffect(router.currentRoute) {
            if (playerExpanded) {
                playerViewModel.collapsePlayer()
            }
        }

        MusicPlayerRoute(
            modifier = Modifier.fillMaxSize(),
            viewModel = playerViewModel,
            router = router,
            onPlayerExpanded = { expanded ->
                playerExpanded = expanded
            }
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                PlayerNavDisplay(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = playerPadding),
                    router = router,
                )

                BottomBar(
                    modifier = Modifier.align(Alignment.BottomCenter),
                    items = menuItems,
                    onClick = { item ->
                        if (item.screen == router.currentRoute::class) return@BottomBar
                        router.reset(item.create())
                    },
                    isSelected = { item ->
                        router.backStack.first()::class == item.screen
                    }
                )
            }
        }
        PlatformBackHandler(playerExpanded) {
            playerViewModel.collapsePlayer()
        }
    }
}

