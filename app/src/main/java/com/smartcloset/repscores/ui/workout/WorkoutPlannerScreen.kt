package com.smartcloset.repscores.ui.workout

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.smartcloset.repscores.data.model.Workout
import com.smartcloset.repscores.ui.components.GymCard
import com.smartcloset.repscores.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutPlannerScreen(
    viewModel: WorkoutPlannerViewModel = hiltViewModel(),
    onStartWorkout: (List<Workout>) -> Unit
) {
    val selectedDay by viewModel.selectedDay.collectAsState()
    val workouts by viewModel.workouts.collectAsState()
    val scrollState = rememberScrollState()
    
    val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    var expandedWorkoutId by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Day Selector
        ScrollableTabRow(
            selectedTabIndex = days.indexOf(selectedDay),
            containerColor = Color.Transparent,
            contentColor = NeonBlue,
            edgePadding = 24.dp,
            divider = {},
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[days.indexOf(selectedDay)]),
                    color = NeonBlue
                )
            }
        ) {
            days.forEach { day ->
                Tab(
                    selected = selectedDay == day,
                    onClick = { viewModel.selectDay(day) },
                    text = { Text(day, style = MaterialTheme.typography.labelLarge) }
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            workouts.forEach { workout ->
                WorkoutExpandableCard(
                    workout = workout,
                    isExpanded = expandedWorkoutId == workout.id,
                    onExpandClick = {
                        expandedWorkoutId = if (expandedWorkoutId == workout.id) null else workout.id
                    },
                    onStartClick = {
                        onStartWorkout(listOf(workout))
                    }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Start All Button
            Button(
                onClick = { onStartWorkout(workouts) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.horizontalGradient(listOf(NeonBlue, SuccessGreen)),
                            shape = MaterialTheme.shapes.medium
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, tint = DarkBackground)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("START FULL SESSION", fontWeight = FontWeight.Bold, color = DarkBackground)
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(100.dp)) // Extra space for bottom nav
        }
    }
}

@Composable
fun WorkoutExpandableCard(
    workout: Workout,
    isExpanded: Boolean,
    onExpandClick: () -> Unit,
    onStartClick: () -> Unit
) {
    GymCard(
        modifier = Modifier
            .clickable { onExpandClick() }
            .animateContentSize()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        workout.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = NeonBlue
                    )
                    Text(
                        workout.muscleGroup,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextGray
                    )
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = TextGray,
                    modifier = Modifier.size(20.dp)
                )
            }

            if (isExpanded) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(workout.description, color = TextWhite, style = MaterialTheme.typography.bodySmall)
                
                Spacer(modifier = Modifier.height(12.dp))
                Text("INSTRUCTIONS:", color = NeonBlue, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                workout.instructions.forEachIndexed { index, instruction ->
                    Text("${index + 1}. $instruction", color = TextGray, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(vertical = 2.dp))
                }

                Spacer(modifier = Modifier.height(16.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        WorkoutInfoChip(Icons.Default.Timer, if(workout.durationMinutes > 0) "${workout.durationMinutes}m" else "Reps")
                        WorkoutInfoChip(Icons.Default.Repeat, "${workout.sets}x${workout.reps}")
                    }

                    Button(
                        onClick = { onStartClick() },
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null, tint = DarkBackground, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("START", color = DarkBackground, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun WorkoutInfoChip(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = TextGray)
    }
}
