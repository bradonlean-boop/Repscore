package com.smartcloset.repscores.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartcloset.repscores.data.model.UserProfile
import com.smartcloset.repscores.data.repository.AuthRepository
import com.smartcloset.repscores.data.repository.FirestoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val profile: UserProfile? = null,
    val isLoading: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val firestoreRepository: FirestoreRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.currentUserFlow.collect { user ->
                user?.let {
                    loadHomeData(it.uid)
                } ?: run {
                    _uiState.value = HomeUiState(isLoading = false)
                }
            }
        }
    }

    private fun loadHomeData(uid: String) {
        firestoreRepository.getUserProfile(uid)
            .onEach { profile ->
                _uiState.value = HomeUiState(profile = profile, isLoading = false)
            }
            .launchIn(viewModelScope)
    }
}
