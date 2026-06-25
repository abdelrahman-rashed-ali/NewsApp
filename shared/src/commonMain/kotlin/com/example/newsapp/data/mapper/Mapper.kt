package com.example.newsapp.data.mapper

import com.example.newsapp.data.local.entity.FavArticle
import com.example.newsapp.data.remote.dto.ArticleDto
import com.example.newsapp.domain.model.Article


fun ArticleDto.toArticle(): Article {
    return Article(
        title = title ?: "",
        author = author ?: "",
        description = description ?: "",
        imageUrl = urlToImage ?: "",
        articleUrl = url ?: "",
        sourceName = source?.name ?: "",
        publishedAt = publishedAt ?: "",
        content = content ?: "",
        isFavorite = false
    )
}

fun FavArticle.toDomain(): Article{
    return Article(
        title = title,
        author = author,
        description = description,
        imageUrl = imageUrl,
        articleUrl = articleUrl,
        sourceName = sourceName,
        publishedAt = publishedAt,
        content = content,
        isFavorite = true
    )
}

fun Article.toFav(): FavArticle {
    return FavArticle(
        title = title,
        author = author,
        description = description,
        imageUrl = imageUrl,
        articleUrl = articleUrl,
        sourceName = sourceName,
        publishedAt = publishedAt,
        content = content
    )
}