package com.example.newsapp.presentation.screen.screen.news.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.usecase.AddToFavoriteUseCase
import com.example.newsapp.domain.usecase.DeleteFromFavoriteUseCase
import com.example.newsapp.domain.usecase.GetFavoriteNewsUseCase
import com.example.newsapp.domain.usecase.GetNewsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NewsViewModel(
    private val getNewsUseCase: GetNewsUseCase,
    private val addToFavoritesUseCase: AddToFavoriteUseCase,
    private val deleteFromFavoritesUseCase: DeleteFromFavoriteUseCase,
    private val getFavoriteArticleUseCase: GetFavoriteNewsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(NewsState())
    val state = _state.asStateFlow()

    init {
        observeNews()
    }

    private fun observeNews() {
        _state.update { it.copy(isLoading = true) }

        viewModelScope.launch {

            combine(
                getNewsUseCase(), getFavoriteArticleUseCase()
            ) { news, favorites ->

                val favSet = favorites.map { it.articleUrl }.toSet()

                news.map { article ->
                    article.copy(
                        isFavorite = favSet.contains(article.articleUrl)
                    )
                }

            }.collect { articles ->
                _state.value = _state.value.copy(
                    isLoading = false, news = articles
                )
            }
        }
    }

    fun onIntent(intent: NewsIntent) {
        when (intent) {
            is NewsIntent.AddToFavorites -> toggleFavorite(intent.article)
            is NewsIntent.DeleteFromFavorites -> toggleFavorite(intent.article)
        }
    }

    private fun toggleFavorite(article: Article) {
        viewModelScope.launch {
            if (article.isFavorite) {
                deleteFromFavoritesUseCase(article.articleUrl)
            } else {
                addToFavoritesUseCase(article)
            }
        }
    }
}