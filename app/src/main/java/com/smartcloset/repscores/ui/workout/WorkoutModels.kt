package com.smartcloset.repscores.ui.workout

import com.smartcloset.repscores.data.model.Workout

object WorkoutData {
    val workoutsByDay = mapOf(
        "Monday" to listOf(
            Workout(
                id = "mon_1",
                name = "Push-Ups",
                description = "Classic chest and triceps exercise.",
                muscleGroup = "Chest",
                durationMinutes = 10,
                caloriesEstimate = 100,
                difficulty = "Medium",
                restIntervalSeconds = 45,
                sets = 4,
                reps = 15,
                instructions = listOf(
                    "Place your hands shoulder-width apart on the floor.",
                    "Keep your body in a straight line from head to heels.",
                    "Lower your chest until it almost touches the floor.",
                    "Push back up to the starting position."
                )
            ),
            Workout(
                id = "mon_2",
                name = "Dumbbell Press",
                description = "Compound movement for chest.",
                muscleGroup = "Chest",
                durationMinutes = 15,
                caloriesEstimate = 150,
                difficulty = "Hard",
                restIntervalSeconds = 60,
                sets = 3,
                reps = 12,
                instructions = listOf(
                    "Lie on a flat bench with a dumbbell in each hand.",
                    "Hold weights at chest level, palms facing forward.",
                    "Press the weights up until arms are fully extended.",
                    "Lower them slowly back to the starting position."
                )
            )
        ),
        "Tuesday" to listOf(
            Workout(
                id = "tue_1",
                name = "Pull-Ups",
                description = "Essential back and bicep movement.",
                muscleGroup = "Back",
                durationMinutes = 12,
                caloriesEstimate = 120,
                difficulty = "Hard",
                restIntervalSeconds = 90,
                sets = 3,
                reps = 8,
                instructions = listOf(
                    "Grip the pull-up bar with palms facing away.",
                    "Pull your body up until your chin is over the bar.",
                    "Lower yourself slowly back down.",
                    "Maintain control throughout the movement."
                )
            )
        ),
        "Wednesday" to listOf(
            Workout(
                id = "wed_1",
                name = "Squats",
                description = "King of all leg exercises.",
                muscleGroup = "Legs",
                durationMinutes = 20,
                caloriesEstimate = 250,
                difficulty = "Hard",
                restIntervalSeconds = 120,
                sets = 4,
                reps = 10,
                instructions = listOf(
                    "Stand with feet shoulder-width apart.",
                    "Lower your hips as if sitting in a chair.",
                    "Keep your back straight and chest up.",
                    "Drive through your heels to return to standing."
                )
            )
        ),
        "Thursday" to listOf(
            Workout(
                id = "thu_1",
                name = "Shoulder Press",
                description = "Build strong and stable shoulders.",
                muscleGroup = "Shoulders",
                durationMinutes = 15,
                caloriesEstimate = 130,
                difficulty = "Medium",
                restIntervalSeconds = 60,
                sets = 3,
                reps = 12,
                instructions = listOf(
                    "Sit or stand with dumbbells at shoulder height.",
                    "Press the weights directly overhead.",
                    "Lower back to shoulders with control.",
                    "Keep core engaged to avoid arching back."
                )
            )
        ),
        "Friday" to listOf(
            Workout(
                id = "fri_1",
                name = "Burpees",
                description = "Full body explosive movement.",
                muscleGroup = "Full Body",
                durationMinutes = 15,
                caloriesEstimate = 200,
                difficulty = "Hard",
                restIntervalSeconds = 45,
                sets = 5,
                reps = 10,
                instructions = listOf(
                    "Start in a standing position.",
                    "Drop into a squat and place hands on floor.",
                    "Kick feet back into a plank, do a push-up.",
                    "Jump feet back to hands and explode upwards."
                )
            )
        ),
        "Saturday" to listOf(
            Workout(
                id = "sat_1",
                name = "Plank",
                description = "Static core stability exercise.",
                muscleGroup = "Core",
                durationMinutes = 10,
                caloriesEstimate = 50,
                difficulty = "Medium",
                restIntervalSeconds = 30,
                sets = 3,
                reps = 1,
                instructions = listOf(
                    "Get into forearm plank position.",
                    "Keep elbows directly under shoulders.",
                    "Maintain a straight line from head to toe.",
                    "Hold the position as long as possible."
                )
            )
        ),
        "Sunday" to listOf(
            Workout(
                id = "sun_1",
                name = "Jogging",
                description = "Steady state cardio for recovery.",
                muscleGroup = "Cardio",
                durationMinutes = 30,
                caloriesEstimate = 300,
                difficulty = "Easy",
                restIntervalSeconds = 0,
                sets = 1,
                reps = 1,
                instructions = listOf(
                    "Maintain a comfortable pace.",
                    "Keep your breathing steady.",
                    "Focus on landing mid-foot.",
                    "Stay hydrated during the run."
                )
            )
        )
    )

    fun getWorkoutsForDay(day: String): List<Workout> {
        return workoutsByDay[day] ?: emptyList()
    }
}
