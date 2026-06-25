package com.example.newsapp.presentation.screen.screen.favorite.viewmodel

import com.example.newsapp.domain.model.Article

data class FavoriteState(
    val isLoading: Boolean = false,
    val news: List<Article> = emptyList(),
    val error: String? = null
)
