package com.example.newsapp.di

import com.example.newsapp.data.local.database.AppDatabase
import com.example.newsapp.data.local.database.getArticleDatabase
import com.example.newsapp.data.local.datasource.LocalDataSource
import com.example.newsapp.data.local.datasource.LocalDataSourceImp
import com.example.newsapp.data.remote.datasource.RemoteDataSource
import com.example.newsapp.data.remote.datasource.RemoteDataSourceImp
import com.example.newsapp.data.repository.ArticleRepositoryImp
import com.example.newsapp.domain.repository.ArticleRepository
import com.example.newsapp.domain.usecase.AddToFavoriteUseCase
import com.example.newsapp.domain.usecase.DeleteFromFavoriteUseCase
import com.example.newsapp.domain.usecase.GetFavoriteNewsUseCase
import com.example.newsapp.domain.usecase.GetNewsUseCase
import com.example.newsapp.presentation.screen.screen.favorite.viewmodel.FavoriteViewModel
import com.example.newsapp.presentation.screen.screen.news.viewmodel.NewsViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val sharedModule = module {
    //UseCase
    factory { GetFavoriteNewsUseCase(get()) }
    factory { AddToFavoriteUseCase(get()) }
    factory { DeleteFromFavoriteUseCase(get()) }
    factory { GetNewsUseCase(get()) }

    //Repository
    single<ArticleRepository> { ArticleRepositoryImp(get(), get()) }

    //DataSource
    single<RemoteDataSource> { RemoteDataSourceImp(get()) }
    single<LocalDataSource> { LocalDataSourceImp(get()) }

    //ViewModel
    viewModelOf(::NewsViewModel)
    viewModelOf(::FavoriteViewModel)

    //database
    single { getArticleDatabase() }
    single { get<AppDatabase>().getFavDao() }

    //Client
    single<HttpClient> {
        HttpClient {

            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                })
            }

            install(HttpTimeout) {
                requestTimeoutMillis = 60_000
            }

            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.ALL
            }
        }
    }
}