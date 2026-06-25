package com.example.newsapp.presentation.screen.screen.news.viewmodel

import com.example.newsapp.domain.model.Article

data class NewsState(
    val isLoading: Boolean = false,
    val news: List<Article> = emptyList(),
    val error: String? = null
)