package com.smartcloset.repscores.ui.home

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.smartcloset.repscores.data.model.Workout
import com.smartcloset.repscores.ui.theme.*
import com.smartcloset.repscores.ui.workout.WorkoutPlannerScreen

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onStartWorkout: (List<Workout>) -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(scrollState)
    ) {
        // Top Header
        HomeHeader(state.profile)

        // Quick Stats
        StatsSection(
            streak = state.profile?.workoutStreak ?: 0,
            calories = state.profile?.caloriesBurned ?: 0,
            workouts = state.profile?.totalWorkouts ?: 0
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Integrated Workout Planner
        Box(modifier = Modifier.heightIn(max = 1000.dp)) {
            WorkoutPlannerScreen(onStartWorkout = onStartWorkout)
        }
    }
}

@Composable
fun HomeHeader(profile: com.smartcloset.repscores.data.model.UserProfile?) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                "G'DAY,",
                style = MaterialTheme.typography.labelMedium,
                color = TextGray,
                fontWeight = FontWeight.Bold
            )
            Text(
                profile?.username ?: "CHAMP",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Black,
                color = TextWhite,
                letterSpacing = 1.sp
            )
        }

        // Profile Pic
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .border(2.dp, NeonBlue, CircleShape)
                .background(GymGray)
        ) {
            if (profile?.profilePicture?.isNotEmpty() == true) {
                AsyncImage(
                    model = profile.profilePicture,
                    contentDescription = "Profile",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.align(Alignment.Center),
                    tint = TextGray
                )
            }
        }
    }
}

@Composable
fun StatsSection(streak: Int, calories: Int, workouts: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(
            label = "STREAK",
            value = "$streak",
            icon = Icons.Default.ElectricBolt,
            color = NeonBlue,
            modifier = Modifier.weight(1f)
        )
        StatCard(
            label = "CALORIES",
            value = "$calories",
            icon = Icons.Default.LocalFireDepartment,
            color = WarningRed,
            modifier = Modifier.weight(1.2f)
        )
        StatCard(
            label = "TOTAL",
            value = "$workouts",
            icon = Icons.Default.Settings, // Replace with workout icon
            color = SuccessGreen,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun StatCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = expandVertically() + fadeIn(),
        modifier = modifier
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = GymGray),
            shape = MaterialTheme.shapes.medium
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.height(8.dp))
                Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black, color = TextWhite)
                Text(label, style = MaterialTheme.typography.labelSmall, color = TextGray)
            }
        }
    }
}
