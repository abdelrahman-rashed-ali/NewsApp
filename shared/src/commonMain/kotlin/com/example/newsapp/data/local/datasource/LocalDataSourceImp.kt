package com.example.newsapp.data.local.datasource

import com.example.newsapp.data.local.dao.FavDao
import com.example.newsapp.data.mapper.toFav
import com.example.newsapp.domain.model.Article

class LocalDataSourceImp(
    private val favDao: FavDao
) : LocalDataSource {

    override suspend fun addToFavorites(article: Article) = favDao.insertFavArticle(article.toFav())
    override fun getAllFavorites() = favDao.getFavArticles()
    override suspend fun deleteFromFavorites(articleId: String) = favDao.deleteFavArticle(articleId)
}