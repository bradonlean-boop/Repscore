package com.smartcloset.repscores.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.smartcloset.repscores.ui.components.GymCard
import com.smartcloset.repscores.ui.theme.*

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
    onLogout: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(scrollState)
            .padding(24.dp)
    ) {
        Text(
            "SETTINGS",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Black,
            letterSpacing = 2.sp,
            color = TextWhite
        )

        Spacer(modifier = Modifier.height(32.dp))

        SettingsSection("PREFERENCES") {
            SettingsToggleItem("Dark Mode", Icons.Default.DarkMode, state.darkMode) { viewModel.toggleDarkMode(it) }
            SettingsToggleItem("Notifications", Icons.Default.Notifications, state.notifications) { viewModel.toggleNotifications(it) }
            SettingsToggleItem("Sound Effects", Icons.AutoMirrored.Filled.VolumeUp, state.soundEffects) { viewModel.toggleSoundEffects(it) }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SettingsSection("UNITS") {
            SettingsClickItem("Weight Unit", "Kilograms (kg)", Icons.Default.MonitorWeight)
            SettingsClickItem("Distance Unit", "Kilometers (km)", Icons.Default.Straighten)
        }

        Spacer(modifier = Modifier.height(24.dp))

        SettingsSection("DATA MANAGEMENT") {
            SettingsClickItem("Clear All Progress", "Permanent action", Icons.Default.DeleteForever, color = WarningRed) {
                showDeleteDialog = true
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SettingsSection("ACCOUNT") {
            SettingsClickItem("Privacy Policy", "", Icons.Default.PrivacyTip)
            SettingsClickItem("Logout", "", Icons.AutoMirrored.Filled.Logout, color = WarningRed) { 
                viewModel.logout()
                onLogout() 
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Clear Progress?") },
            text = { Text("This will permanently delete all your workout sessions and stats. This cannot be undone.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.clearProgress()
                    showDeleteDialog = false
                }) {
                    Text("CLEAR", color = WarningRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("CANCEL")
                }
            }
        )
    }
}

@Composable
fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column {
        Text(
            title,
            style = MaterialTheme.typography.labelMedium,
            color = NeonBlue,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        GymCard {
            Column(content = content)
        }
    }
}

@Composable
fun SettingsToggleItem(label: String, icon: ImageVector, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = TextGray, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(label, color = TextWhite)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = SuccessGreen,
                checkedTrackColor = SuccessGreen.copy(alpha = 0.5f),
                uncheckedThumbColor = TextGray,
                uncheckedTrackColor = GymGray
            )
        )
    }
}

@Composable
fun SettingsClickItem(label: String, value: String, icon: ImageVector, color: Color = TextWhite, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = if (color == WarningRed) WarningRed else TextGray, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(label, color = color)
        }
        if (value.isNotEmpty()) {
            Text(value, color = TextGray, style = MaterialTheme.typography.bodySmall)
        } else {
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TextGray)
        }
    }
}
