package com.smartcloset.repscores.ui.workout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartcloset.repscores.data.model.Workout
import com.smartcloset.repscores.data.model.WorkoutSession
import com.smartcloset.repscores.data.repository.AuthRepository
import com.smartcloset.repscores.data.repository.FirestoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WorkoutSessionState(
    val currentWorkoutIndex: Int = 0,
    val isPaused: Boolean = false,
    val timeLeft: Int = 0,
    val isResting: Boolean = false,
    val totalCaloriesBurned: Int = 0,
    val isFinished: Boolean = false
)

@HiltViewModel
class WorkoutViewModel @Inject constructor(
    private val firestoreRepository: FirestoreRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _sessionState = MutableStateFlow(WorkoutSessionState())
    val sessionState: StateFlow<WorkoutSessionState> = _sessionState.asStateFlow()

    private var activeWorkouts: List<Workout> = emptyList()

    fun startSession(workouts: List<Workout>) {
        activeWorkouts = workouts
        if (workouts.isNotEmpty()) {
            _sessionState.value = WorkoutSessionState(
                timeLeft = workouts[0].durationMinutes * 60
            )
            startTimer()
        }
    }

    private fun startTimer() {
        viewModelScope.launch {
            while (!_sessionState.value.isFinished && !_sessionState.value.isPaused) {
                delay(1000)
                val currentState = _sessionState.value
                if (currentState.timeLeft > 0) {
                    _sessionState.value = currentState.copy(timeLeft = currentState.timeLeft - 1)
                } else {
                    nextWorkout()
                }
            }
        }
    }

    fun togglePause() {
        _sessionState.value = _sessionState.value.copy(isPaused = !_sessionState.value.isPaused)
        if (!_sessionState.value.isPaused) startTimer()
    }

    fun skipWorkout() {
        nextWorkout()
    }

    private fun nextWorkout() {
        val currentState = _sessionState.value
        
        if (!currentState.isResting) {
            // Finished an exercise, now rest
            _sessionState.value = currentState.copy(
                isResting = true,
                timeLeft = activeWorkouts[currentState.currentWorkoutIndex].restIntervalSeconds
            )
        } else {
            // Finished rest, move to next exercise
            val nextIndex = currentState.currentWorkoutIndex + 1
            if (nextIndex < activeWorkouts.size) {
                _sessionState.value = currentState.copy(
                    currentWorkoutIndex = nextIndex,
                    isResting = false,
                    timeLeft = if (activeWorkouts[nextIndex].durationMinutes > 0) 
                        activeWorkouts[nextIndex].durationMinutes * 60 
                    else 30, // Default 30s if it's rep-based but we want a timer
                    totalCaloriesBurned = currentState.totalCaloriesBurned + activeWorkouts[currentState.currentWorkoutIndex].caloriesEstimate
                )
            } else {
                finishSession()
            }
        }
    }

    private fun finishSession() {
        _sessionState.value = _sessionState.value.copy(isFinished = true)
        val user = authRepository.currentUser
        if (user != null) {
            viewModelScope.launch {
                val session = WorkoutSession(
                    userId = user.uid,
                    workoutName = "Daily Session",
                    durationMinutes = activeWorkouts.sumOf { it.durationMinutes },
                    caloriesBurned = _sessionState.value.totalCaloriesBurned,
                    completedExercises = activeWorkouts.size
                )
                firestoreRepository.saveWorkoutSession(session)
            }
        }
    }
}
