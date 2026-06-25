package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.repository.ArticleRepository

class GetFavoriteNewsUseCase(
    private val articleRepository: ArticleRepository
) {
    suspend operator fun invoke() = articleRepository.getFavoriteArticles()
}