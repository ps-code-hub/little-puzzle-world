package com.littlepuzzleworld.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.shape.RoundedCornerShape
import com.littlepuzzleworld.domain.repository.PictureRepository
import com.littlepuzzleworld.domain.model.CompletedActivity
import androidx.navigation.NavController

@Composable
fun ParentSettingsScreen(
    repository: PictureRepository,
    onBack: () -> Unit,
    navController: NavController
) {
    val completedActivities = repository.getCompletedActivities()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Text(
                text = "Parent Settings",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Completed Activities",
                    style = MaterialTheme.typography.titleMedium
                )
                if (completedActivities.isEmpty()) {
                    Text(
                        text = "No activities completed yet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    completedActivities.forEach { activity ->
                        CompletedItem(activity = activity)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        androidx.compose.material3.Button(
            onClick = { /* clear history */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Clear History")
        }
    }
}

@Composable
private fun CompletedItem(
    activity: CompletedActivity
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = activity.pictureName,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "${activity.difficulty} • ${activity.attempts} attempt(s)",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
    androidx.compose.material3.Divider()
}
