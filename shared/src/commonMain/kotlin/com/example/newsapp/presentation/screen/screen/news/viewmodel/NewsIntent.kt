package com.example.newsapp.presentation.screen.screen.news.viewmodel

import com.example.newsapp.domain.model.Article


sealed interface NewsIntent{
    data class AddToFavorites(val article: Article): NewsIntent
    data class DeleteFromFavorites(val article : Article): NewsIntent
}