package com.example.newsapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.newsapp.data.local.dao.FavDao
import com.example.newsapp.data.local.entity.FavArticle

@Database(entities = [FavArticle::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getFavDao(): FavDao
}

expect fun getArticleDatabase(): AppDatabase