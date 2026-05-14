package com.smartcloset.repscores.data.model

import com.google.firebase.Timestamp

data class UserProfile(
    val uid: String = "",
    val username: String = "",
    val email: String = "",
    val profilePicture: String = "",
    val height: Double = 0.0,
    val weight: Double = 0.0,
    val fitnessGoal: String = "",
    val joinDate: Timestamp = Timestamp.now(),
    val totalWorkouts: Int = 0,
    val workoutStreak: Int = 0,
    val caloriesBurned: Int = 0
) {
    val bmi: Double
        get() = if (height > 0) weight / ((height / 100) * (height / 100)) else 0.0
}

data class Workout(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val muscleGroup: String = "",
    val durationMinutes: Int = 0,
    val caloriesEstimate: Int = 0,
    val difficulty: String = "Medium", // Easy, Medium, Hard
    val restIntervalSeconds: Int = 60,
    val sets: Int = 3,
    val reps: Int = 12,
    val imageUrl: String = "",
    val instructions: List<String> = emptyList()
)

data class WorkoutSession(
    val id: String = "",
    val userId: String = "",
    val date: Timestamp = Timestamp.now(),
    val workoutName: String = "",
    val durationMinutes: Int = 0,
    val caloriesBurned: Int = 0,
    val completedExercises: Int = 0,
    val totalExercises: Int = 0
)

data class ProgressEntry(
    val id: String = "",
    val userId: String = "",
    val date: Timestamp = Timestamp.now(),
    val weight: Double = 0.0,
    val bodyFatPercentage: Double = 0.0
)
