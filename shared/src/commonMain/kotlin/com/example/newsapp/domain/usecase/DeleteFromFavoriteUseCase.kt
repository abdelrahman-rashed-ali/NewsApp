package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.repository.ArticleRepository

class DeleteFromFavoriteUseCase (
    private val articleRepository: ArticleRepository
){
    suspend operator fun invoke(articleId : String) = articleRepository.deleteFromFavorites(articleId)
}