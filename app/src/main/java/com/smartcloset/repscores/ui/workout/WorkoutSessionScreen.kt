package com.smartcloset.repscores.ui.workout

import androidx.compose.animation.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.smartcloset.repscores.data.model.Workout
import com.smartcloset.repscores.ui.theme.*

@Composable
fun WorkoutSessionScreen(
    workouts: List<Workout>,
    onFinish: () -> Unit,
    viewModel: WorkoutViewModel = hiltViewModel()
) {
    val state by viewModel.sessionState.collectAsState()
    
    LaunchedEffect(Unit) {
        viewModel.startSession(workouts)
    }

    if (state.isFinished) {
        CompletionOverlay(onFinish)
    }

    val currentWorkout = workouts.getOrNull(state.currentWorkoutIndex) ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (state.isResting) "REST" else "EXERCISE ${state.currentWorkoutIndex + 1}/${workouts.size}",
            color = if (state.isResting) WarningRed else SuccessGreen,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
        
        Text(
            text = if (state.isResting) "Get Ready".uppercase() else currentWorkout.name.uppercase(),
            color = TextWhite,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Circular Timer
        val totalTime = if (state.isResting) 
            currentWorkout.restIntervalSeconds 
        else if (currentWorkout.durationMinutes > 0) 
            currentWorkout.durationMinutes * 60 
        else 30 // Fallback for rep-based exercises

        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(280.dp)) {
            Canvas(modifier = Modifier.size(280.dp)) {
                drawArc(
                    color = GymGray,
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                )
                drawArc(
                    brush = Brush.sweepGradient(
                        if (state.isResting) listOf(WarningRed, Color.Yellow, WarningRed)
                        else listOf(NeonBlue, SuccessGreen, NeonBlue)
                    ),
                    startAngle = -90f,
                    sweepAngle = (state.timeLeft.toFloat() / totalTime) * 360f,
                    useCenter = false,
                    style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = formatTime(state.timeLeft),
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontWeight = FontWeight.Black,
                        fontSize = 64.sp
                    ),
                    color = TextWhite
                )
                Text("REMAINING", color = TextGray, style = MaterialTheme.typography.labelMedium)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.togglePause() },
                modifier = Modifier
                    .size(64.dp)
                    .background(DarkSurface, MaterialTheme.shapes.extraLarge)
            ) {
                Icon(
                    imageVector = if (state.isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                    contentDescription = null,
                    tint = NeonBlue,
                    modifier = Modifier.size(32.dp)
                )
            }

            IconButton(
                onClick = { viewModel.skipWorkout() },
                modifier = Modifier
                    .size(64.dp)
                    .background(DarkSurface, MaterialTheme.shapes.extraLarge)
            ) {
                Icon(
                    imageVector = Icons.Default.SkipNext,
                    contentDescription = null,
                    tint = TextWhite,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(48.dp))
    }
}

@Composable
fun CompletionOverlay(onFinish: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground.copy(alpha = 0.9f)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("WORKOUT COMPLETE!", color = SuccessGreen, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Black)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = onFinish, colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen)) {
                Text("DONE", color = DarkBackground, fontWeight = FontWeight.Bold)
            }
        }
    }
}

fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return "%02d:%02d".format(mins, secs)
}
