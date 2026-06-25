package com.example.newsapp.presentation.screen.screen.favorite.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.domain.usecase.DeleteFromFavoriteUseCase
import com.example.newsapp.domain.usecase.GetFavoriteNewsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val getFavoriteNewsUseCase: GetFavoriteNewsUseCase,
    private val deleteFromFavoriteUseCase: DeleteFromFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FavoriteState())
    val state = _state.asStateFlow()


    fun onIntent(intent: FavoriteIntent) {
        when (intent) {
            is FavoriteIntent.GetFavoriteNews -> getFavoriteNews()
            is FavoriteIntent.DeleteFromFavorites -> deleteFromFavorites(intent.articleId)
        }
    }

    private fun getFavoriteNews() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            getFavoriteNewsUseCase().collect { data ->
                _state.update { it.copy(isLoading = false, news = data) }
            }
        }
    }

    private fun deleteFromFavorites(articleId: String) {
        viewModelScope.launch {
            deleteFromFavoriteUseCase(articleId)
        }
    }
}