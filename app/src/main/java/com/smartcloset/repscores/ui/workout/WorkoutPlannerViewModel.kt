package com.smartcloset.repscores.ui.workout

import androidx.lifecycle.ViewModel
import com.smartcloset.repscores.data.model.Workout
import com.smartcloset.repscores.data.repository.WorkoutRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class WorkoutPlannerViewModel @Inject constructor(
    private val workoutRepository: WorkoutRepository
) : ViewModel() {

    private val _selectedDay = MutableStateFlow("Monday")
    val selectedDay: StateFlow<String> = _selectedDay.asStateFlow()

    private val _workouts = MutableStateFlow<List<Workout>>(emptyList())
    val workouts: StateFlow<List<Workout>> = _workouts.asStateFlow()

    init {
        loadWorkouts("Monday")
    }

    fun selectDay(day: String) {
        _selectedDay.value = day
        loadWorkouts(day)
    }

    private fun loadWorkouts(day: String) {
        _workouts.value = workoutRepository.getWorkoutsForDayName(day)
    }
}
