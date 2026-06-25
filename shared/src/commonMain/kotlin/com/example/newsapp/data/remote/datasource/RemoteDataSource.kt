package com.example.newsapp.data.remote.datasource

import com.example.newsapp.data.remote.dto.NewsResponseDto

interface RemoteDataSource {
    suspend fun getNews(): NewsResponseDto
}