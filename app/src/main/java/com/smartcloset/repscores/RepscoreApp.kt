package com.smartcloset.repscores

import android.app.Application
import android.util.Log
import com.google.firebase.FirebaseApp
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class RepscoreApp : Application() {
    override fun onCreate() {
        super.onCreate()
        try {
            FirebaseApp.initializeApp(this)
            Log.d("RepscoreApp", "Firebase initialized successfully")
        } catch (e: Exception) {
            Log.e("RepscoreApp", "Firebase initialization failed: ${e.message}", e)
        }
    }
}
