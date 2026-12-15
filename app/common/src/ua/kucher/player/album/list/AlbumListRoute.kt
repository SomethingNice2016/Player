package ua.kucher.player.album.list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import ua.kucher.player.navigation.AppRouter
import ua.kucher.player.navigation.navigateToAlbum
import ua.kucher.player.navigation.navigateToAlbumSearch

@Composable
internal fun AlbumListRoute(
    navigator: AppRouter,
    viewModel: AlbumListViewModel
) {

    val uiState by viewModel.uiState.collectAsState()

    AlbumListScreen(
        uiState = uiState,
        onRefresh = viewModel::refresh,
        onBackClick = navigator::navigateBack,
        onSearch = navigator::navigateToAlbumSearch,
        onAlbumClick = navigator::navigateToAlbum,
        onMenuClick = { id ->

        }
    )
}