package com.littlepuzzleworld.ui.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.littlepuzzleworld.data.repository.InMemoryPictureRepository
import com.littlepuzzleworld.ui.theme.LittlePuzzleTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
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
                onParentSettings = { navController.navigate("parent_settings") }
            )
        }
        composable("categories") {
            CategoriesScreen(
                repository = repository,
                onPictureSelected = { pictureId ->
                    navController.navigate("puzzle?pictureId=$pictureId")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("pictures") {
            PicturesListScreen(
                repository = repository,
                onPictureSelected = { pictureId ->
                    navController.navigate("puzzle?pictureId=$pictureId")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("puzzle") {
            val pictureId = navController.currentBackStackEntryAsState()?.value?.arguments?.getString("pictureId") ?: ""
            PuzzleScreen(
                repository = repository,
                pictureId = pictureId,
                onBack = { navController.popBackStack() }
            )
        }
        composable("parent_settings") {
            ParentSettingsScreen(
                repository = repository,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
