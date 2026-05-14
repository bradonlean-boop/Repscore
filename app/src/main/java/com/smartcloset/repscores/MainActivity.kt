package com.smartcloset.repscores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.rememberNavController
import com.smartcloset.repscores.ui.ThemeViewModel
import com.smartcloset.repscores.ui.navigation.SetupNavGraph
import com.smartcloset.repscores.ui.theme.RepscoresTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val isDarkMode by themeViewModel.isDarkMode.collectAsState()
            RepscoresTheme(darkTheme = isDarkMode) {
                val navController = rememberNavController()
                SetupNavGraph(navController = navController)
            }
        }
    }
}
