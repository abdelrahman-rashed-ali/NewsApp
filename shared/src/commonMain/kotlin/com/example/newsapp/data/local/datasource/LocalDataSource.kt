package com.example.newsapp.data.local.datasource

import com.example.newsapp.data.local.entity.FavArticle
import com.example.newsapp.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface LocalDataSource {
    suspend fun addToFavorites(article: Article)
    fun getAllFavorites(): Flow<List<FavArticle>>
    suspend fun deleteFromFavorites(articleId: String)
}