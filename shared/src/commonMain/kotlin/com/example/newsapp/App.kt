package com.example.newsapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.newsapp.presentation.screen.navigation.BottomBar
import com.example.newsapp.presentation.screen.navigation.NavGraph
import com.example.newsapp.presentation.screen.screen.favorite.view.FavoriteScreen
import com.example.newsapp.presentation.screen.screen.news.view.NewsScreen

@Composable
fun App() {
    MaterialTheme {

        val navController = rememberNavController()

        Scaffold(
            bottomBar = {
                BottomBar(navController)
            }
        ) { padding ->

            Box(modifier = Modifier.padding(padding)) {
                NavGraph(navController)
            }
        }
    }
}