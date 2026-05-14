package com.smartcloset.repscores.ui.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartcloset.repscores.data.model.ProgressEntry
import com.smartcloset.repscores.data.model.WorkoutSession
import com.smartcloset.repscores.data.repository.AuthRepository
import com.smartcloset.repscores.data.repository.FirestoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

data class ProgressUiState(
    val workoutSessions: List<WorkoutSession> = emptyList(),
    val weightHistory: List<ProgressEntry> = emptyList(),
    val totalCalories: Int = 0,
    val totalWorkouts: Int = 0,
    val totalDuration: Int = 0,
    val weeklySummary: Map<Int, Int> = emptyMap() // DayOfWeek to Calories
)

@HiltViewModel
class ProgressViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val firestoreRepository: FirestoreRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProgressUiState())
    val uiState: StateFlow<ProgressUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.currentUserFlow.collect { user ->
                user?.let {
                    loadProgressData(it.uid)
                }
            }
        }
    }

    private fun loadProgressData(uid: String) {
        combine(
            firestoreRepository.getWorkoutSessions(uid),
            firestoreRepository.getProgressHistory(uid)
        ) { sessions, history ->
            val weeklySummary = calculateWeeklySummary(sessions)
            ProgressUiState(
                workoutSessions = sessions,
                weightHistory = history,
                totalCalories = sessions.sumOf { it.caloriesBurned },
                totalWorkouts = sessions.size,
                totalDuration = sessions.sumOf { it.durationMinutes },
                weeklySummary = weeklySummary
            )
        }.onEach { state ->
            _uiState.value = state
        }.launchIn(viewModelScope)
    }

    private fun calculateWeeklySummary(sessions: List<WorkoutSession>): Map<Int, Int> {
        val calendar = Calendar.getInstance()
        val currentWeek = calendar.get(Calendar.WEEK_OF_YEAR)
        val currentYear = calendar.get(Calendar.YEAR)
        
        return sessions.filter {
            calendar.time = it.date.toDate()
            calendar.get(Calendar.WEEK_OF_YEAR) == currentWeek && calendar.get(Calendar.YEAR) == currentYear
        }.groupBy {
            calendar.time = it.date.toDate()
            calendar.get(Calendar.DAY_OF_WEEK)
        }.mapValues { entry ->
            entry.value.sumOf { it.caloriesBurned }
        }
    }
}
