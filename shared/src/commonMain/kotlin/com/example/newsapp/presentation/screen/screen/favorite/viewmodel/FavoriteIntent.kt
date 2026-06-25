package com.example.newsapp.presentation.screen.screen.favorite.viewmodel

sealed interface FavoriteIntent {
    data object GetFavoriteNews : FavoriteIntent
    data class DeleteFromFavorites(val articleId : String) : FavoriteIntent
}