package ua.kucher.player.album.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import ua.kucher.player.navigation.AppRouter
import ua.kucher.player.navigation.navigateToAlbum

@Composable
internal fun AlbumSearchRoute(
    router: AppRouter,
    viewModel: AlbumSearchViewModel
) {

    val uiState by viewModel.uiState.collectAsState()

    AlbumSearchScreen(
        uiState = uiState,
        onSearch = viewModel::search,
        onBackClick = router::navigateBack,
        onAlbumClick = router::navigateToAlbum,
        onMenuClick = { id ->

        }
    )
}