package ua.kucher.player.setting

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ua.kucher.player.data.settings.SettingsRepository
import ua.kucher.player.entity.PlayerThemeVariant

internal class SettingViewModel(
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    val uiState = settingsRepository.getColorTheme().map { theme ->
        SettingUiState(
            theme = theme
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = SettingUiState()
    )

    fun setTheme(theme: PlayerThemeVariant) {
        viewModelScope.launch {
            settingsRepository.setColorTheme(theme)
        }
    }

}