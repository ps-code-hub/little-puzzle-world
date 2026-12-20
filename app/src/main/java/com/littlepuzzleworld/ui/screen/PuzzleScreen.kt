package com.littlepuzzleworld.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import com.littlepuzzleworld.domain.model.Picture
import com.littlepuzzleworld.domain.repository.PictureRepository
import com.littlepuzzleworld.domain.model.Progress
import androidx.navigation.NavController
import java.util.concurrent.TimeUnit

@Composable
fun PuzzleScreen(
    repository: PictureRepository,
    pictureId: String,
    onBack: () -> Unit,
    navController: NavController
) {
    val picture = repository.getPictureById(pictureId)
    val pieceCount = remember { mutableIntStateOf(picture?.pieceCount ?: 4) }
    val piecesPlaced = remember { mutableIntStateOf(0) }
    val completed = remember { mutableStateOf(false) }
    val startTime = remember { System.currentTimeMillis() }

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
                text = picture?.name ?: "Puzzle",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        // Puzzle board - visual representation of pieces
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                if (completed.value) {
                    Text(
                        text = "Completed! 🎉",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    Text(
                        text = "${piecesPlaced.value} / ${pieceCount.value} pieces placed",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (i in 0 until pieceCount.value) {
                PuzzlePiece(
                    index = i,
                    isPlaced = i < piecesPlaced.value,
                    onPlace = {
                        if (i >= piecesPlaced.value) {
                            piecesPlaced.value = i + 1
                            if (i + 1 >= pieceCount.value) {
                                completed.value = true
                                val timeTaken = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - startTime)
                                repository.savePuzzleResult(
                                    Progress(
                                        pictureId = picture?.id ?: "",
                                        pictureName = picture?.name ?: "",
                                        category = picture?.category ?: "",
                                        difficulty = "easy",
                                        piecesPlaced = pieceCount.value,
                                        totalPieces = pieceCount.value,
                                        timeTakenSeconds = timeTaken,
                                        completed = true
                                    )
                                )
                            }
                        }
                    }
                )
            }
        }

        Text(
            text = if (completed.value) "Great job!" else "Tap pieces to place them",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PuzzlePiece(
    index: Int,
    isPlaced: Boolean,
    onPlace: () -> Unit
) {
    val color = if (isPlaced) Color(0x1ABC9C) else Color(0x9B59B6)
    Card(
        modifier = Modifier
            .size(60.dp)
            .clickable { onPlace() },
        shape = RoundedCornerShape(8.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = color.copy(alpha = 0.2f)
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = (index + 1).toString(),
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                ),
                color = if (isPlaced) Color(0x1ABC9C) else Color(0x9B59B6)
            )
        }
    }
}
