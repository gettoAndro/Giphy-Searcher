package com.example.giphysearcher.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.giphysearcher.ui.features.gif_detail.GifDetailScreenRoot
import com.example.giphysearcher.ui.features.searcher.GifSearcherScreenRoot

@Composable
fun AppNavigationRoot(modifier: Modifier) {
    val navController = rememberNavController()
    AppNavigation(
        modifier = modifier,
        navController = navController)
}

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navController: NavHostController) {
    Column(modifier = modifier) {
        NavHost(navController = navController,
            startDestination = Screen.GifSearcherScreen) {
            composable<Screen.GifSearcherScreen> {
                GifSearcherScreenRoot(navController)
            }
            composable<Screen.GifDetailScreen> {
                GifDetailScreenRoot(navController)
            }
        }
    }
}