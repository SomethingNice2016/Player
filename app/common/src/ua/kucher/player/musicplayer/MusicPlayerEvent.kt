package ua.kucher.player.musicplayer

internal sealed interface MusicPlayerEvent {
    data object CollapsePlayer : MusicPlayerEvent
    data object ExpandPlayer : MusicPlayerEvent
}