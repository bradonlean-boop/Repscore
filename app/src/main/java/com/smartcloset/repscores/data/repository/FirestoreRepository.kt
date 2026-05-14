package com.smartcloset.repscores.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.smartcloset.repscores.data.model.ProgressEntry
import com.smartcloset.repscores.data.model.UserProfile
import com.smartcloset.repscores.data.model.WorkoutSession
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestoreRepository @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    // User Profile
    fun getUserProfile(uid: String): Flow<UserProfile?> = callbackFlow {
        val subscription = firestore.collection("users").document(uid)
            .addSnapshotListener { snapshot, _ ->
                trySend(snapshot?.toObject(UserProfile::class.java))
            }
        awaitClose { subscription.remove() }
    }

    suspend fun saveUserProfile(profile: UserProfile) {
        firestore.collection("users").document(profile.uid).set(profile).await()
    }

    suspend fun updateProfilePicture(uid: String, url: String) {
        firestore.collection("users").document(uid).update("profilePicture", url).await()
    }

    // Workout Sessions
    suspend fun saveWorkoutSession(session: WorkoutSession) {
        firestore.collection("workout_sessions").add(session).await()
        // Increment total workouts, calories and update streak
        val userRef = firestore.collection("users").document(session.userId)
        firestore.runTransaction { transaction ->
            val snapshot = transaction.get(userRef)
            val currentTotal = snapshot.getLong("totalWorkouts") ?: 0
            val currentCalories = snapshot.getLong("caloriesBurned") ?: 0
            val currentStreak = snapshot.getLong("workoutStreak") ?: 0
            
            // Basic streak logic: if last workout was today or yesterday, increment or keep.
            // Simplified for now: always increment if it's a new day.
            // In a real app, you'd compare dates.
            transaction.update(userRef, "totalWorkouts", currentTotal + 1)
            transaction.update(userRef, "caloriesBurned", currentCalories + session.caloriesBurned)
            transaction.update(userRef, "workoutStreak", currentStreak + 1)
        }.await()
    }

    fun getWorkoutSessions(userId: String): Flow<List<WorkoutSession>> = callbackFlow {
        val subscription = firestore.collection("workout_sessions")
            .whereEqualTo("userId", userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val sessions = snapshot?.toObjects(WorkoutSession::class.java) ?: emptyList()
                // Sort manually if index is missing, or just sort by date
                trySend(sessions.sortedByDescending { it.date })
            }
        awaitClose { subscription.remove() }
    }

    // Progress
    suspend fun saveProgress(entry: ProgressEntry) {
        firestore.collection("progress").add(entry).await()
    }

    fun getProgressHistory(userId: String): Flow<List<ProgressEntry>> = callbackFlow {
        val subscription = firestore.collection("progress")
            .whereEqualTo("userId", userId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val history = snapshot?.toObjects(ProgressEntry::class.java) ?: emptyList()
                trySend(history.sortedBy { it.date })
            }
        awaitClose { subscription.remove() }
    }

    suspend fun clearUserStats(uid: String) {
        val batch = firestore.batch()
        
        // Reset user profile stats
        val userRef = firestore.collection("users").document(uid)
        batch.update(userRef, mapOf(
            "totalWorkouts" to 0,
            "workoutStreak" to 0,
            "caloriesBurned" to 0
        ))

        // Delete workout sessions
        val sessions = firestore.collection("workout_sessions")
            .whereEqualTo("userId", uid).get().await()
        for (doc in sessions.documents) {
            batch.delete(doc.reference)
        }

        // Delete progress entries
        val progress = firestore.collection("progress")
            .whereEqualTo("userId", uid).get().await()
        for (doc in progress.documents) {
            batch.delete(doc.reference)
        }

        batch.commit().await()
    }
}
