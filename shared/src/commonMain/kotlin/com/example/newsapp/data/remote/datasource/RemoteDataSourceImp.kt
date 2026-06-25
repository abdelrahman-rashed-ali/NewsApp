package com.example.newsapp.data.remote.datasource

import com.example.newsapp.data.remote.dto.NewsResponseDto
import com.example.newsapp.shared.BuildKonfig.API_KEY
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
class RemoteDataSourceImp (
    private val client: HttpClient
): RemoteDataSource {

    override suspend fun getNews(): NewsResponseDto {
        val response = client.get("$BASE_URL/$ENDPOINT?country=$COUNTRY&apiKey=$API_KEY")
        return response.body()
    }

    companion object {
        private const val BASE_URL = "https://newsapi.org/v2"
        private const val COUNTRY = "us"
        private const val ENDPOINT = "top-headlines"
    }
}