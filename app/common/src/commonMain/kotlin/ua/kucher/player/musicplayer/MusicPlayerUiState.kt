package ua.kucher.player.musicplayer

import androidx.compose.runtime.Immutable
import ua.kucher.player.common.SongUi
import ua.kucher.player.playback.PlaybackController

@Immutable
internal data class MusicPlayerUiState(
    val currentSong: SongUi,
    val artworks: Map<Long, String?>,
    val displayProgress: String,
    val progress: Long,
    val isPlaying: Boolean,
    val isShuffle: Boolean,
    val repeatMode: PlaybackController.RepeatMode
)