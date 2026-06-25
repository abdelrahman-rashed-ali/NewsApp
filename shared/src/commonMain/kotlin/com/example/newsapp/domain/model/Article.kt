package com.example.newsapp.domain.model

data class Article(
    val title: String,
    val author: String,
    val description: String,
    val imageUrl: String,
    val articleUrl: String,
    val sourceName: String,
    val publishedAt: String,
    val content: String,
    val isFavorite : Boolean
)