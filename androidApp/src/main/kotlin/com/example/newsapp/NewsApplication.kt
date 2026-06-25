package com.example.newsapp

import android.app.Application
import com.example.newsapp.data.local.database.appContext
import org.koin.android.ext.koin.androidContext

class NewsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        appContext = this

       initKoin {
           androidContext(this@NewsApplication)
       }
    }
}