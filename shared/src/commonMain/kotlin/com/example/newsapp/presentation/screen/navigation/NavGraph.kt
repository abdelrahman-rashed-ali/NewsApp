package com.example.newsapp.presentation.screen.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.newsapp.presentation.screen.screen.favorite.view.FavoriteScreen
import com.example.newsapp.presentation.screen.screen.news.view.NewsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Route.News,
        modifier = modifier
    ) {

        composable<Route.News> {
            NewsScreen()
        }

        composable<Route.Favorite> {
            FavoriteScreen()
        }
    }
}