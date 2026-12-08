package ua.kucher.player.musicplayer

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import ua.kucher.player.core.common.toBool
import ua.kucher.player.core.ui.utils.ObserveOneTimeEvents
import ua.kucher.player.navigation.AppRouter
import ua.kucher.player.song.menu.SongMenuRoute

private const val ANIMATION_DURATION_MILLIS = 500

@Composable
internal fun MusicPlayerRoute(
    modifier: Modifier = Modifier,
    viewModel: MusicPlayerViewModel,
    router: AppRouter,
    onPlayerExpanded: (Boolean) -> Unit,
    content: @Composable () -> Unit = {}
) {

    val state by viewModel.uiState.collectAsState(null)

    val scope = rememberCoroutineScope()

    val expandPlayerProgress = remember {
        Animatable(0F)
    }

    var job: Job? by remember {
        mutableStateOf(null)
    }

    var showSongMenu by remember {
        mutableStateOf(false)
    }

    var selectedSongId by remember {
        mutableLongStateOf(0L)
    }

    onPlayerExpanded(expandPlayerProgress.value.toBool())

    ObserveOneTimeEvents(viewModel.event) { event ->
        when (event) {
            MusicPlayerEvent.CollapsePlayer -> {
                job?.cancel()
                job = scope.launch {
                    expandPlayerProgress.animateTo(
                        targetValue = 0F,
                        animationSpec = tween(
                            durationMillis = ANIMATION_DURATION_MILLIS
                        )
                    )
                }
            }

            MusicPlayerEvent.ExpandPlayer -> {
                job?.cancel()
                job = scope.launch {
                    expandPlayerProgress.animateTo(
                        targetValue = 1F,
                        animationSpec = tween(
                            durationMillis = ANIMATION_DURATION_MILLIS
                        )
                    )
                }
            }
        }
    }

    MusicPlayerScreen(
        modifier = modifier,
        content = content,
        state = state,
        expandPlayerProgress = expandPlayerProgress,
        onPlay = viewModel::playById,
        onForward = viewModel::forward,
        onPrevious = viewModel::back,
        onPlayPause = viewModel::playPause,
        onShuffle = viewModel::shuffle,
        onRepeat = viewModel::repeat,
        onSeek = viewModel::seekToPosition,
        onTitleLongClick = viewModel::copySongTitle,
        onArtistLongClick = viewModel::copyArtistName,
        collapsePlayer = viewModel::collapsePlayer,
        expandPlayer = viewModel::expandPlayer,
        onVerticalDrag = { delta ->
            job?.cancel()
            job = scope.launch {
                expandPlayerProgress.snapTo((expandPlayerProgress.value - delta).coerceIn(0F, 1F))
            }
        },
        onMenuClick = { id ->
            selectedSongId = id
            showSongMenu = true
        }
    )

    SongMenuRoute(
        songId = selectedSongId,
        showSongMenu = showSongMenu,
        router = router,
        onDismiss = {
            showSongMenu = false
        }
    )
}