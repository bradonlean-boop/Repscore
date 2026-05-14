package com.smartcloset.repscores.data.repository

import com.smartcloset.repscores.data.model.Workout
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WorkoutRepository @Inject constructor() {

    fun getWorkoutsForDay(dayOfWeek: Int): List<Workout> {
        return when (dayOfWeek) {
            Calendar.MONDAY -> getMondayWorkouts()
            Calendar.TUESDAY -> getTuesdayWorkouts()
            Calendar.WEDNESDAY -> getWednesdayWorkouts()
            Calendar.THURSDAY -> getThursdayWorkouts()
            Calendar.FRIDAY -> getFridayWorkouts()
            Calendar.SATURDAY -> getSaturdayWorkouts()
            Calendar.SUNDAY -> getSundayWorkouts()
            else -> getMondayWorkouts()
        }
    }
    
    fun getWorkoutsForDayName(dayName: String): List<Workout> {
        return when (dayName.lowercase()) {
            "monday" -> getMondayWorkouts()
            "tuesday" -> getTuesdayWorkouts()
            "wednesday" -> getWednesdayWorkouts()
            "thursday" -> getThursdayWorkouts()
            "friday" -> getFridayWorkouts()
            "saturday" -> getSaturdayWorkouts()
            "sunday" -> getSundayWorkouts()
            else -> getMondayWorkouts()
        }
    }

    private fun getMondayWorkouts(): List<Workout> = listOf(
        createWorkout("mon_1", "Standard Push-ups", "Chest, Triceps", "Fundamental upper body exercise.", "Beginner", 15, 3, 45, listOf("Hands slightly wider than shoulders.", "Lower chest to floor.", "Exhale on push.")),
        createWorkout("mon_2", "Diamond Push-ups", "Triceps, Chest", "Targets triceps intensely.", "Intermediate", 12, 3, 60, listOf("Form diamond with hands.", "Keep elbows close.")),
        createWorkout("mon_3", "Incline Push-ups", "Lower Chest", "Easier version using elevated surface.", "Beginner", 15, 3, 45, listOf("Hands on bench/step.", "Maintain straight body.")),
        createWorkout("mon_4", "Dips (Chair/Bench)", "Triceps, Shoulders", "Classic tricep builder.", "Beginner", 12, 3, 60, listOf("Hands on edge of chair.", "Lower hips, push up.")),
        createWorkout("mon_5", "Wide Push-ups", "Outer Chest", "Focuses on chest width.", "Intermediate", 12, 3, 60, listOf("Hands very wide.", "Focus on chest contraction.")),
        createWorkout("mon_6", "Plank to Push-up", "Core, Chest", "Dynamic stability.", "Intermediate", 10, 3, 60, listOf("Start in forearm plank.", "Push up to high plank.")),
        createWorkout("mon_7", "Archer Push-ups", "Chest, Shoulders", "Unilateral focus.", "Advanced", 8, 3, 90, listOf("Extend one arm while lowering.", "Switch sides each rep.")),
        createWorkout("mon_8", "Decline Push-ups", "Upper Chest", "Feet elevated version.", "Intermediate", 10, 3, 60, listOf("Feet on bench.", "Hands on floor.")),
        createWorkout("mon_9", "Floor Press", "Chest, Triceps", "Like bench press but on floor.", "Beginner", 15, 3, 60, listOf("Lie on back.", "Press arms up.")),
        createWorkout("mon_10", "Cobra Push-ups", "Lower Back, Triceps", "Spine extension focus.", "Beginner", 12, 3, 45, listOf("Start face down.", "Push upper body up, hips stay.")),
        createWorkout("mon_11", "Clapping Push-ups", "Explosive Chest", "Plyometric power.", "Advanced", 8, 3, 90, listOf("Explode up.", "Clap hands mid-air.")),
        createWorkout("mon_12", "Close Grip Push-ups", "Triceps", "Hands under shoulders.", "Intermediate", 12, 3, 60, listOf("Keep elbows tucked.", "Drive through palms."))
    )

    private fun getTuesdayWorkouts(): List<Workout> = listOf(
        createWorkout("tue_1", "Classic Pull-ups", "Lats, Biceps", "Ultimate back builder.", "Intermediate", 8, 3, 90, listOf("Overhand grip.", "Pull chin over bar.")),
        createWorkout("tue_2", "Chin-ups", "Biceps, Lats", "Underhand grip version.", "Beginner", 8, 3, 60, listOf("Palms facing you.", "Focus on biceps.")),
        createWorkout("tue_3", "Wide Grip Pull-ups", "Outer Back", "Width focus.", "Advanced", 6, 3, 90, listOf("Very wide grip.", "No swinging.")),
        createWorkout("tue_4", "Inverted Rows", "Upper Back", "Horizontal pulling.", "Beginner", 12, 3, 60, listOf("Pull chest to bar/table.", "Heels on ground.")),
        createWorkout("tue_5", "Superman", "Lower Back", "Spine health.", "Beginner", 15, 3, 45, listOf("Lie face down.", "Lift arms/legs simultaneously.")),
        createWorkout("tue_6", "Bird Dog", "Core, Back", "Stability and balance.", "Beginner", 12, 3, 45, listOf("On all fours.", "Extend opposite arm/leg.")),
        createWorkout("tue_7", "Dead Hangs", "Grip Strength", "Isometric back engagement.", "Beginner", 0, 3, 60, listOf("Hang from bar.", "Keep shoulders active."), duration = 1),
        createWorkout("tue_8", "Commando Pull-ups", "Lats, Obliques", "Neutral grip focus.", "Intermediate", 8, 3, 90, listOf("Grip bar sideways.", "Pull head to one side.")),
        createWorkout("tue_9", "Scapular Pull-ups", "Shoulder Health", "Small range movement.", "Beginner", 12, 3, 45, listOf("Hang straight.", "Pull shoulder blades down.")),
        createWorkout("tue_10", "Renegade Rows", "Back, Core", "Anti-rotation focus.", "Intermediate", 10, 3, 60, listOf("Push-up position.", "Row one arm at a time.")),
        createWorkout("tue_11", "Y-Raises", "Upper Back", "Rear delts focus.", "Beginner", 15, 3, 45, listOf("Lie face down.", "Lift arms in Y shape.")),
        createWorkout("tue_12", "Reverse Snow Angels", "Upper Back", "Full range movement.", "Intermediate", 12, 3, 60, listOf("Lie face down.", "Sweep arms from hips to head."))
    )

    private fun getWednesdayWorkouts(): List<Workout> = listOf(
        createWorkout("wed_1", "Bodyweight Squats", "Quads, Glutes", "Fundamental leg movement.", "Beginner", 20, 4, 60, listOf("Feet shoulder-width.", "Keep back straight.")),
        createWorkout("wed_2", "Forward Lunges", "Quads, Hips", "Unilateral leg power.", "Beginner", 20, 3, 60, listOf("Step forward.", "Back knee nearly touches floor.")),
        createWorkout("wed_3", "Glute Bridges", "Glutes, Hamstrings", "Posterior chain focus.", "Beginner", 20, 3, 45, listOf("Lie on back.", "Lift hips toward ceiling.")),
        createWorkout("wed_4", "Bulgarian Split Squats", "Quads", "Intense unilateral work.", "Intermediate", 10, 3, 90, listOf("Rear foot elevated.", "Squat on one leg.")),
        createWorkout("wed_5", "Calf Raises", "Calves", "Lower leg focus.", "Beginner", 25, 4, 30, listOf("Stand on toes.", "Lower slowly.")),
        createWorkout("wed_6", "Sumo Squats", "Inner Thighs", "Wide stance version.", "Beginner", 15, 3, 60, listOf("Wide feet, toes out.", "Focus on adductors.")),
        createWorkout("wed_7", "Side Lunges", "Glutes, Adductors", "Lateral movement.", "Beginner", 16, 3, 60, listOf("Step to the side.", "Keep other leg straight.")),
        createWorkout("wed_8", "Jump Squats", "Leg Power", "Plyometric legs.", "Intermediate", 12, 3, 90, listOf("Explode from squat.", "Land softly.")),
        createWorkout("wed_9", "Wall Sit", "Quads", "Isometric endurance.", "Beginner", 0, 3, 60, listOf("Back against wall.", "Legs at 90 degrees."), duration = 1),
        createWorkout("wed_10", "Single Leg Glute Bridge", "Glutes", "Balanced glute work.", "Intermediate", 12, 3, 60, listOf("One leg in air.", "Drive through heel.")),
        createWorkout("wed_11", "Pistol Squat (Assisted)", "Quads, Balance", "High level leg work.", "Advanced", 6, 3, 90, listOf("One leg squat.", "Hold something for balance.")),
        createWorkout("wed_12", "Curtsy Lunges", "Glutes, Hips", "Target side glutes.", "Intermediate", 16, 3, 60, listOf("Step back and across.", "Keep chest up."))
    )

    private fun getThursdayWorkouts(): List<Workout> = listOf(
        createWorkout("thu_1", "Pike Push-ups", "Shoulders", "Bodyweight shoulder press.", "Intermediate", 10, 3, 60, listOf("V-shape position.", "Lower head toward floor.")),
        createWorkout("thu_2", "Classic Plank", "Abs, Core", "Core stability.", "Beginner", 0, 3, 60, listOf("Forearms and toes.", "Keep body straight."), duration = 1),
        createWorkout("thu_3", "Bicycle Crunches", "Abs, Obliques", "Dynamic core work.", "Beginner", 20, 3, 45, listOf("Opposite elbow to knee.", "Pedal legs.")),
        createWorkout("thu_4", "Russian Twists", "Obliques", "Rotational core strength.", "Beginner", 30, 3, 45, listOf("Sit, lean back.", "Rotate torso side to side.")),
        createWorkout("thu_5", "Leg Raises", "Lower Abs", "Lower core focus.", "Intermediate", 15, 3, 60, listOf("Lie on back.", "Lift straight legs.")),
        createWorkout("thu_6", "Mountain Climbers", "Core, Shoulders", "High intensity core.", "Beginner", 40, 3, 60, listOf("Plank position.", "Drive knees to chest.")),
        createWorkout("thu_7", "Side Plank (Left)", "Obliques", "Lateral stability.", "Beginner", 0, 2, 45, listOf("Balance on one arm.", "Keep hips high."), duration = 1),
        createWorkout("thu_8", "Side Plank (Right)", "Obliques", "Lateral stability.", "Beginner", 0, 2, 45, listOf("Switch to other side.", "Maintain straight line."), duration = 1),
        createWorkout("thu_9", "Hollow Body Hold", "Core", "Gymnastic core base.", "Intermediate", 0, 3, 45, listOf("Lie on back.", "Lift arms/legs, low back flat."), duration = 1),
        createWorkout("thu_10", "Shoulder Taps", "Shoulders, Core", "Anti-rotation stability.", "Beginner", 20, 3, 45, listOf("High plank.", "Tap opposite shoulder.")),
        createWorkout("thu_11", "V-Ups", "Full Abs", "Intense core contraction.", "Advanced", 10, 3, 60, listOf("Reach for toes.", "Fold body in half.")),
        createWorkout("thu_12", "Plank Jacks", "Core, Cardio", "Jumping in plank.", "Intermediate", 20, 3, 60, listOf("Plank position.", "Jump feet out and in."))
    )

    private fun getFridayWorkouts(): List<Workout> = listOf(
        createWorkout("fri_1", "Burpees", "Full Body", "All-in-one burner.", "Intermediate", 12, 4, 90, listOf("Squat, jump, pushup, jump.")),
        createWorkout("fri_2", "High Knees", "Cardio", "Fast feet movement.", "Beginner", 0, 3, 45, listOf("Run in place.", "Knees high."), duration = 1),
        createWorkout("fri_3", "Star Jumps", "Explosive", "Plyometric power.", "Intermediate", 10, 3, 60, listOf("Jump into X shape.")),
        createWorkout("fri_4", "Box Jumps (or Step-ups)", "Power", "Leg explosion.", "Intermediate", 10, 3, 90, listOf("Jump onto sturdy surface.", "Land soft.")),
        createWorkout("fri_5", "Spiderman Push-ups", "Chest, Core", "Crawling movement.", "Intermediate", 10, 3, 60, listOf("Knee to elbow while lowering.")),
        createWorkout("fri_6", "Walking Lunges", "Legs", "Dynamic lunging.", "Beginner", 20, 3, 60, listOf("Lunge forward and walk.")),
        createWorkout("fri_7", "Bear Crawls", "Full Body", "Primitive movement.", "Intermediate", 0, 3, 60, listOf("On all fours, knees off floor.", "Crawl forward/back."), duration = 1),
        createWorkout("fri_8", "Tuck Jumps", "Explosive", "Intense lower body power.", "Advanced", 8, 3, 90, listOf("Jump and pull knees to chest.")),
        createWorkout("fri_9", "Diamond Push-ups", "Triceps", "Repeat for exhaustion.", "Intermediate", 12, 3, 60, listOf("Focus on form.")),
        createWorkout("fri_10", "Flutter Kicks", "Lower Abs", "Endurance core.", "Beginner", 0, 3, 60, listOf("Small fast kicks."), duration = 1),
        createWorkout("fri_11", "Plank", "Core", "Finish strong.", "Beginner", 0, 3, 60, listOf("Hold as long as possible."), duration = 1),
        createWorkout("fri_12", "Jumping Jacks", "Cardio", "Active cool down.", "Beginner", 50, 2, 30, listOf("Classic movement."))
    )

    private fun getSaturdayWorkouts(): List<Workout> = getThursdayWorkouts().map { it.copy(id = "sat_${it.id}", reps = it.reps + 5) } // Mix of core + mobility usually

    private fun getSundayWorkouts(): List<Workout> = listOf(
        createWorkout("sun_1", "Cat-Cow Stretch", "Spine", "Mobility.", "Beginner", 10, 2, 0, listOf("Arch and round back.")),
        createWorkout("sun_2", "Downward Dog", "Full Body", "Yoga pose.", "Beginner", 0, 2, 30, listOf("Inverted V shape."), duration = 1),
        createWorkout("sun_3", "Child's Pose", "Recovery", "Relaxation.", "Beginner", 0, 2, 60, listOf("Rest on heels."), duration = 2),
        createWorkout("sun_4", "Cobra Stretch", "Abdominals", "Stretch front body.", "Beginner", 0, 2, 30, listOf("Lie flat, push up chest."), duration = 1),
        createWorkout("sun_5", "Pigeon Pose (Left)", "Hips", "Deep hip opener.", "Beginner", 0, 1, 60, listOf("One leg forward and bent."), duration = 1),
        createWorkout("sun_6", "Pigeon Pose (Right)", "Hips", "Deep hip opener.", "Beginner", 0, 1, 60, listOf("Switch legs."), duration = 1),
        createWorkout("sun_7", "Deep Squat Hold", "Hips, Ankles", "Functional mobility.", "Beginner", 0, 2, 60, listOf("Sit in deep squat."), duration = 1),
        createWorkout("sun_8", "Shoulder Dislocates", "Shoulders", "Using a stick or band.", "Beginner", 15, 2, 0, listOf("Move arms overhead and back.")),
        createWorkout("sun_9", "Neck Rotations", "Neck", "Relieve tension.", "Beginner", 10, 2, 0, listOf("Slow circles.")),
        createWorkout("sun_10", "Wrist Mobility", "Wrists", "Prep for pushups.", "Beginner", 20, 2, 0, listOf("Roll and stretch wrists.")),
        createWorkout("sun_11", "Hip Circles", "Hips", "Dynamic mobility.", "Beginner", 20, 2, 0, listOf("Big circles with hips.")),
        createWorkout("sun_12", "Walking", "Recovery", "Active rest.", "Beginner", 0, 1, 0, listOf("Brisk walk for 20 mins."), duration = 20)
    )

    private fun createWorkout(id: String, name: String, muscle: String, desc: String, diff: String, reps: Int, sets: Int, rest: Int, instructions: List<String>, duration: Int = 0): Workout {
        return Workout(
            id = id,
            name = name,
            muscleGroup = muscle,
            description = desc,
            difficulty = diff,
            reps = reps,
            sets = sets,
            restIntervalSeconds = rest,
            instructions = instructions,
            durationMinutes = duration,
            caloriesEstimate = (sets * reps * 0.5 + duration * 5).toInt()
        )
    }
}
