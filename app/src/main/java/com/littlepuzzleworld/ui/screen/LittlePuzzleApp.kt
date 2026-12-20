package com.littlepuzzleworld.ui.screen

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.littlepuzzleworld.data.repository.InMemoryPictureRepository
import com.littlepuzzleworld.ui.theme.LittlePuzzleTheme
import com.littlepuzzleworld.ui.viewmodel.CategoriesViewModel
import com.littlepuzzleworld.ui.viewmodel.HomeViewModel
import com.littlepuzzleworld.ui.viewmodel.ParentSettingsViewModel
import com.littlepuzzleworld.ui.viewmodel.PuzzleViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                LittlePuzzleTheme {
                    LittlePuzzleApp()
                }
            }
        }
    }
}

@Composable
fun LittlePuzzleApp() {
    val navController = rememberNavController()
    val repository = InMemoryPictureRepository()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                repository = repository,
                onStartPuzzle = { navController.navigate("categories") },
                onMyPictures = { navController.navigate("pictures") },
                onParentSettings = { navController.navigate("parent_settings") },
                navController = navController
            )
        }
        composable("categories") {
            CategoriesScreen(
                repository = repository,
                onPictureSelected = { pictureId ->
                    navController.navigate("puzzle?pictureId=$pictureId")
                },
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }
        composable("pictures") {
            PicturesListScreen(
                repository = repository,
                onPictureSelected = { pictureId ->
                    navController.navigate("puzzle?pictureId=$pictureId")
                },
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }
        composable("puzzle") {
            val pictureId = navController.currentBackStackEntryAsState()?.arguments?.getString("pictureId") ?: ""
            PuzzleScreen(
                repository = repository,
                pictureId = pictureId,
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }
        composable("parent_settings") {
            ParentSettingsScreen(
                repository = repository,
                onBack = { navController.popBackStack() },
                navController = navController
            )
        }
    }
}
