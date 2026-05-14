package com.smartcloset.repscores.ui.progress

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberBottomAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberStartAxis
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.core.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.core.cartesian.data.lineSeries
import com.smartcloset.repscores.ui.components.GymCard
import com.smartcloset.repscores.ui.theme.*

@Composable
fun ProgressScreen(
    viewModel: ProgressViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()
    val modelProducer = remember { CartesianChartModelProducer.build() }

    LaunchedEffect(state.weightHistory) {
        if (state.weightHistory.isNotEmpty()) {
            modelProducer.runTransaction {
                lineSeries {
                    series(state.weightHistory.map { it.weight })
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(scrollState)
            .padding(24.dp)
    ) {
        Text(
            "ANALYTICS",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Black,
            letterSpacing = 2.sp,
            color = TextWhite
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Key Stats
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ProgressStatItem("CALORIES", "${state.totalCalories}", SuccessGreen, Modifier.weight(1f))
            ProgressStatItem("WORKOUTS", "${state.totalWorkouts}", NeonBlue, Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        ProgressStatItem("TOTAL DURATION", "${state.totalDuration} mins", Color(0xFFFFA500), Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(32.dp))

        // Chart Section
        Text("WEIGHT TREND (kg)", color = NeonBlue, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
        GymCard {
            Box(modifier = Modifier.padding(16.dp).height(200.dp)) {
                CartesianChartHost(
                    chart = rememberCartesianChart(
                        rememberLineCartesianLayer(),
                        startAxis = rememberStartAxis(),
                        bottomAxis = rememberBottomAxis(),
                    ),
                    modelProducer = modelProducer,
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Recent Activity
        Text("RECENT SESSIONS", color = NeonBlue, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
        state.workoutSessions.take(5).forEach { session ->
            RecentSessionRow(session.workoutName, "${session.durationMinutes}m", "${session.caloriesBurned} kcal")
            Spacer(modifier = Modifier.height(8.dp))
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun ProgressStatItem(label: String, value: String, color: Color, modifier: Modifier) {
    GymCard(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall, color = TextGray)
            Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Black, color = color)
        }
    }
}

@Composable
fun RecentSessionRow(name: String, duration: String, calories: String) {
    GymCard {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(name, color = TextWhite, fontWeight = FontWeight.Bold)
                Text(duration, color = TextGray, style = MaterialTheme.typography.bodySmall)
            }
            Text(calories, color = SuccessGreen, fontWeight = FontWeight.Black)
        }
    }
}
