package com.smartcloset.repscores.ui.profile

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageMetadata
import com.smartcloset.repscores.data.model.UserProfile
import com.smartcloset.repscores.data.repository.AuthRepository
import com.smartcloset.repscores.data.repository.FirestoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

private const val TAG = "ProfileViewModel"

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val firestoreRepository: FirestoreRepository,
    private val storage: FirebaseStorage
) : ViewModel() {

    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile.asStateFlow()

    private val _isUploading = MutableStateFlow(false)
    val isUploading: StateFlow<Boolean> = _isUploading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        observeCurrentUser()
    }

    private fun observeCurrentUser() {
        viewModelScope.launch {
            authRepository.currentUserFlow.collect { user ->
                if (user != null) {
                    loadProfile(user.uid)
                } else {
                    _userProfile.value = null
                }
            }
        }
    }

    private fun loadProfile(uid: String) {
        viewModelScope.launch {
            firestoreRepository.getUserProfile(uid).collect { profile ->
                _userProfile.value = profile
            }
        }
    }

    fun uploadProfilePicture(uri: Uri) {
        val uid = authRepository.currentUser?.uid ?: run {
            _error.value = "User not authenticated"
            return
        }
        
        viewModelScope.launch {
            try {
                _isUploading.value = true
                _error.value = null
                Log.d(TAG, "Starting upload for URI: $uri")

                // 1. Prepare Storage Reference
                val fileRef = storage.reference.child("profile_pictures/$uid.jpg")
                
                // 2. Set Metadata (optional but good practice)
                val metadata = StorageMetadata.Builder()
                    .setContentType("image/jpeg")
                    .build()

                // 3. Upload File
                val uploadTask = fileRef.putFile(uri, metadata)
                
                // Monitor progress if needed, but we await for completion
                uploadTask.await()
                Log.d(TAG, "File uploaded successfully")

                // 4. Get Download URL
                val downloadUrl = fileRef.downloadUrl.await().toString()
                Log.d(TAG, "Download URL obtained: $downloadUrl")

                // 5. Update Firestore
                firestoreRepository.updateProfilePicture(uid, downloadUrl)
                Log.d(TAG, "Firestore updated with new URL")

                // The local state will be updated via the firestoreRepository listener
                
            } catch (e: Exception) {
                Log.e(TAG, "Upload failed", e)
                _error.value = "Upload failed: ${e.localizedMessage ?: "Unknown error"}"
            } finally {
                _isUploading.value = false
            }
        }
    }

    fun updateProfile(profile: UserProfile) {
        viewModelScope.launch {
            try {
                firestoreRepository.saveUserProfile(profile)
            } catch (e: Exception) {
                _error.value = "Failed to update profile: ${e.localizedMessage}"
            }
        }
    }

    fun clearError() {
        _error.value = null
    }

    fun logout() {
        authRepository.logout()
    }
}
