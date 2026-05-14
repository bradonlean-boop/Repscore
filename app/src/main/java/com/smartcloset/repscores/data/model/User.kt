package com.smartcloset.repscores.data.model

import com.google.firebase.Timestamp

data class User(
    val uid: String = "",
    val username: String = "",
    val email: String = "",
    val height: Double = 0.0,
    val weight: Double = 0.0,
    val fitnessGoal: String = "",
    val calories: Int = 0,
    val streak: Int = 0,
    val workoutsCompleted: Int = 0,
    val createdAt: Timestamp = Timestamp.now()
)
