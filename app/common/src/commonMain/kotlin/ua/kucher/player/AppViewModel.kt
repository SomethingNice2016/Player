package ua.kucher.player

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ua.kucher.player.data.settings.SettingsRepository

internal class AppViewModel(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val uiState = settingsRepository.getColorTheme().map { theme ->
        AppUiState(
            theme = theme
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = AppUiState()
    )
}