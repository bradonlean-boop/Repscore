package com.smartcloset.repscores.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartcloset.repscores.data.ThemeManager
import com.smartcloset.repscores.data.repository.AuthRepository
import com.smartcloset.repscores.data.repository.FirestoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val darkMode: Boolean = true,
    val notifications: Boolean = true,
    val soundEffects: Boolean = true
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val themeManager: ThemeManager,
    private val authRepository: AuthRepository,
    private val firestoreRepository: FirestoreRepository
) : ViewModel() {

    val uiState: StateFlow<SettingsUiState> = combine(
        themeManager.isDarkMode,
        themeManager.isNotificationsEnabled,
        themeManager.isSoundEffectsEnabled
    ) { dark, notify, sound ->
        SettingsUiState(dark, notify, sound)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SettingsUiState())

    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch { themeManager.setDarkMode(enabled) }
    }

    fun toggleNotifications(enabled: Boolean) {
        viewModelScope.launch { themeManager.setNotifications(enabled) }
    }

    fun toggleSoundEffects(enabled: Boolean) {
        viewModelScope.launch { themeManager.setSoundEffects(enabled) }
    }

    fun clearProgress() {
        val uid = authRepository.currentUser?.uid ?: return
        viewModelScope.launch {
            firestoreRepository.clearUserStats(uid)
        }
    }

    fun logout() {
        authRepository.logout()
    }
}
