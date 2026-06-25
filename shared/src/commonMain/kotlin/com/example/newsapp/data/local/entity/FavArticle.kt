package com.example.newsapp.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_articles")
data class FavArticle(
    @PrimaryKey val articleUrl: String,
    @ColumnInfo val title: String,
    @ColumnInfo val author: String,
    @ColumnInfo val description: String,
    @ColumnInfo val imageUrl: String,
    @ColumnInfo val sourceName: String,
    @ColumnInfo val publishedAt: String,
    @ColumnInfo val content: String,
)
