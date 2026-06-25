package com.example.newsapp.domain.repository

import com.example.newsapp.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface ArticleRepository {
    fun getNews(): Flow<List<Article>>
    fun getFavoriteArticles(): Flow<List<Article>>
    suspend fun addToFavorites(article: Article)
    suspend fun deleteFromFavorites(articleId : String)
}