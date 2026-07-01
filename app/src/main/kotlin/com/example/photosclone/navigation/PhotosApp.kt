package com.example.photosclone.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.photosclone.feature.camera.CameraScreen
import com.example.photosclone.feature.gallery.GalleryScreen
import com.example.photosclone.feature.people.PeopleScreen
import com.example.photosclone.feature.search.SearchScreen

private enum class TopLevelDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    GALLERY("gallery", "Photos", Icons.Filled.PhotoLibrary),
    PEOPLE("people", "People", Icons.Filled.Person),
    SEARCH("search", "Search", Icons.Filled.Search),
    CAMERA("camera", "Camera", Icons.Filled.CameraAlt),
}

@Composable
fun PhotosApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                TopLevelDestination.entries.forEach { destination ->
                    val selected = currentDestination?.hierarchy?.any {
                        it.route == destination.route
                    } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TopLevelDestination.GALLERY.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(TopLevelDestination.GALLERY.route) { GalleryScreen() }
            composable(TopLevelDestination.PEOPLE.route) { PeopleScreen() }
            composable(TopLevelDestination.SEARCH.route) { SearchScreen() }
            composable(TopLevelDestination.CAMERA.route) { CameraScreen() }
        }
    }
}
