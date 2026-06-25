package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.repository.ArticleRepository

class AddToFavoriteUseCase (
    private val articleRepository: ArticleRepository
){
    suspend operator fun invoke(article: Article) = articleRepository.addToFavorites(article)
}