package com.example.newsapp.data.repository

import com.example.newsapp.data.local.datasource.LocalDataSource
import com.example.newsapp.data.mapper.toArticle
import com.example.newsapp.data.mapper.toDomain
import com.example.newsapp.data.remote.datasource.RemoteDataSource
import com.example.newsapp.domain.model.Article
import com.example.newsapp.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class ArticleRepositoryImp(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
) : ArticleRepository {

    override fun getNews(): Flow<List<Article>> = flow {
       emit(remoteDataSource.getNews().articles.map { it.toArticle() })
    }

    override fun getFavoriteArticles(): Flow<List<Article>> {
        return localDataSource.getAllFavorites().map { favArticles -> favArticles.map { it.toDomain() } }
    }

    override suspend fun addToFavorites(article: Article) = localDataSource.addToFavorites(article)
    override suspend fun deleteFromFavorites(articleId: String) = localDataSource.deleteFromFavorites(articleId)
}
