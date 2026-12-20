package com.littlepuzzleworld.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.icons.filled.ArrowBack
import androidx.compose.material3.icons.default.AboutArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import com.littlepuzzleworld.domain.repository.PictureRepository
import androidx.navigation.NavController

@Composable
fun CategoriesScreen(
    repository: PictureRepository,
    onPictureSelected: (String) -> Unit,
    onBack: () -> Unit,
    navController: NavController
) {
    val viewModel = androidx.lifecycle.viewmodel.compose.viewModel<CategoriesViewModel> {
        CategoriesViewModel(repository)
    }
    val categories by viewModel.categories.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val pictures by viewModel.pictures.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                androidx.compose.material3.Icon(
                    imageVector = AboutArrowBack,
                    contentDescription = "Back"
                )
            }
            Text(
                text = "Categories",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        if (selectedCategory != null) {
            Text(
                text = selectedCategory,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                pictures.forEach { picture ->
                    CategoryCard(
                        picture = picture,
                        onClick = { onPictureSelected(picture.id) }
                    )
                }
            }
        } else {
            Text(
                text = "Choose a category",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(24.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->
                    CategoryCard(
                        label = category,
                        pictureCount = viewModel.getPictureCount(category),
                        onClick = { viewModel.selectCategory(category) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryCard(
    label: String = "",
    pictureCount: Int = 0,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(16.dp)
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = androidx.compose.foundation.layout.RowScope Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (label.isNotEmpty()) label else "Puzzle",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            androidx.compose.foundation.layout.Spacer(
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "$pictureCount puzzles",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CategoryCard(
    picture: com.littlepuzzleworld.domain.model.Picture,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(16.dp)
    ) {
        androidx.compose.foundation.layout.Row(
            modifier = androidx.compose.foundation.layout.RowScope Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = picture.name,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            androidx.compose.foundation.layout.Spacer(
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${picture.pieceCount} pieces",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun Spacer(modifier: Modifier) = androidx.compose.foundation.layout.Spacer(modifier = modifier)
