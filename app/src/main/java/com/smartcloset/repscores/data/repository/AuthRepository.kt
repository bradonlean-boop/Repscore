package com.smartcloset.repscores.data.repository

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import com.smartcloset.repscores.data.model.UserProfile
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "AuthRepository"

@Singleton
class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    val currentUserFlow: Flow<FirebaseUser?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            trySend(firebaseAuth.currentUser)
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    val currentUser: FirebaseUser?
        get() = auth.currentUser

    suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            auth.signInWithEmailAndPassword(email, password).await()
            Log.d(TAG, "Login successful: $email")
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e(TAG, "Login failed: ${e.message}", e)
            Result.failure(mapFirebaseException(e))
        }
    }

    suspend fun register(
        user: UserProfile,
        password: String
    ): Result<Unit> {
        return try {
            val result = auth.createUserWithEmailAndPassword(user.email, password).await()
            val uid = result.user?.uid ?: throw Exception("User ID not found")
            
            val finalUser = user.copy(uid = uid)
            
            // Save to Firestore
            firestore.collection("users")
                .document(uid)
                .set(finalUser)
                .await()
            
            Log.d(TAG, "Registration successful: ${user.email}")
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e(TAG, "Registration failed: ${e.message}", e)
            Result.failure(mapFirebaseException(e))
        }
    }

    suspend fun forgotPassword(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(mapFirebaseException(e))
        }
    }

    fun logout() {
        auth.signOut()
    }

    private fun mapFirebaseException(e: Exception): Exception {
        Log.e(TAG, "Firebase Auth Error: ${e.message}", e)
        return if (e is FirebaseAuthException) {
            when (e.errorCode) {
                "ERROR_INVALID_EMAIL" -> Exception("Invalid email format")
                "ERROR_WRONG_PASSWORD" -> Exception("Incorrect password")
                "ERROR_USER_NOT_FOUND" -> Exception("User not found")
                "ERROR_EMAIL_ALREADY_IN_USE" -> Exception("This email is already registered")
                "ERROR_WEAK_PASSWORD" -> Exception("Password is too weak")
                "ERROR_NETWORK_REQUEST_FAILED" -> Exception("Network error. Please check your connection")
                "ERROR_CONFIGURATION_NOT_FOUND" -> Exception("Firebase Authentication is not enabled in the Console. Please enable Email/Password auth.")
                else -> Exception(e.localizedMessage ?: "An internal error occurred: ${e.errorCode}")
            }
        } else {
            Exception(e.localizedMessage ?: "An unexpected error occurred")
        }
    }
}
