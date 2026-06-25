package com.example.newsapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.example.newsapp.data.local.entity.FavArticle
import kotlinx.coroutines.flow.Flow

@Dao
interface FavDao {
    @Insert(onConflict = REPLACE)
    suspend fun insertFavArticle(favArticle: FavArticle)

    @Query("SELECT * FROM favorite_articles")
    fun getFavArticles(): Flow<List<FavArticle>>

    @Query("DELETE FROM favorite_articles WHERE articleUrl = :articleUrl")
    suspend fun deleteFavArticle(articleUrl: String)
}