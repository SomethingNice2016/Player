package ua.kucher.player

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ua.kucher.player.album.detail.AlbumDetailViewModel
import ua.kucher.player.album.list.AlbumListViewModel
import ua.kucher.player.album.search.AlbumSearchViewModel
import ua.kucher.player.artist.detail.ArtistDetailViewModel
import ua.kucher.player.artist.list.ArtistListViewModel
import ua.kucher.player.artist.search.ArtistSearchViewModel
import ua.kucher.player.home.HomeViewModel
import ua.kucher.player.musicplayer.MusicPlayerViewModel
import ua.kucher.player.setting.SettingViewModel
import ua.kucher.player.song.allsongs.AllSongViewModel
import ua.kucher.player.song.favorite.FavoriteSongViewModel
import ua.kucher.player.song.menu.SongMenuViewModel
import ua.kucher.player.song.search.SongsSearchViewModel

internal val viewModelsModule = module {

    viewModel {
        AppViewModel(
            settingsRepository = get()
        )
    }

    viewModel {
        MusicPlayerViewModel(
            playbackController = get(),
            songRepository = get(),
            songMapper = get(),
            timeFormatter = get(),
            clipboardController = get(),
        )
    }

    viewModel {
        SongsSearchViewModel(
            playbackController = get(),
            songRepository = get(),
            songMapper = get(),
        )
    }

    viewModel {
        HomeViewModel(
            songRepository = get(),
            artistRepository = get(),
            albumRepository = get(),
            playbackController = get(),
            songMapper = get(),
        )
    }

    viewModel {
        AllSongViewModel(
            songRepository = get(),
            artistRepository = get(),
            albumRepository = get(),
            playbackController = get(),
            songMapper = get(),
        )
    }

    viewModel {
        FavoriteSongViewModel(
            songRepository = get(),
            artistRepository = get(),
            albumRepository = get(),
            playbackController = get(),
            songMapper = get(),
        )
    }

    viewModel {
        ArtistListViewModel(
            artistRepository = get(),
        )
    }

    viewModel {
        ArtistSearchViewModel(
            artistRepository = get(),
        )
    }

    viewModel {
        AlbumListViewModel(
            albumRepository = get(),
        )
    }

    viewModel {
        AlbumSearchViewModel(
            albumRepository = get(),
        )
    }

    viewModel {
        SettingViewModel(
            settingsRepository = get()
        )
    }

    viewModel { [songId: Long] ->
        SongMenuViewModel(
            songId = songId,
            mapper = get(),
            playbackController = get(),
            sharingManager = get(),
            songRepository = get(),
        )
    }

    viewModel { [albumId: Long] ->
        AlbumDetailViewModel(
            albumId = albumId,
            albumRepository = get(),
            songRepository = get(),
            playbackController = get(),
            mapper = get()
        )
    }

    viewModel { [artistId: Long] ->
        ArtistDetailViewModel(
            artistId = artistId,
            artistRepository = get(),
            albumRepository = get(),
            songRepository = get(),
            playbackController = get(),
            mapper = get()
        )
    }
}