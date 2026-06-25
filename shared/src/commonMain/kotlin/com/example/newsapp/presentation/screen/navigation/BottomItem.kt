package com.example.newsapp.presentation.screen.navigation

import newsapp.shared.generated.resources.Res
import newsapp.shared.generated.resources.home
import newsapp.shared.generated.resources.love
import org.jetbrains.compose.resources.DrawableResource

data class BottomNavItem(
    val title: String,
    val icon: DrawableResource,
    val route: Route
)
val bottomItems = listOf(
    BottomNavItem("Home", Res.drawable.home, Route.News),
    BottomNavItem("Favorites", Res.drawable.love, Route.Favorite)
)