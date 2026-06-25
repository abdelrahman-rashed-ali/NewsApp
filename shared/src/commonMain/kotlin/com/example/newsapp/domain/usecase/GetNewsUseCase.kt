package com.example.newsapp.domain.usecase

import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow

class GetNewsUseCase (
    private val articleRepository: ArticleRepository
){
     operator fun invoke(): Flow<List<Article>> = articleRepository.getNews()
}