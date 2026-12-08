package ua.kucher.player.artist.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import ua.kucher.player.navigation.AppRouter
import ua.kucher.player.navigation.navigateToArtist

@Composable
internal fun ArtistSearchRoute(
    router: AppRouter,
    viewModel: ArtistSearchViewModel
) {

    val uiState by viewModel.uiState.collectAsState()

    ArtistSearchScreen(
        uiState = uiState,
        onSearch = viewModel::search,
        onBackClick = router::navigateBack,
        onArtistClick = router::navigateToArtist,
        onMenuClick = { id ->

        },
    )
}