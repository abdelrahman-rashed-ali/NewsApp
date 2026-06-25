package com.example.newsapp

import com.example.newsapp.di.sharedModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration
import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()

actual fun initKoin(koinDeclaration: KoinAppDeclaration?) {
    startKoin {
        koinDeclaration?.invoke(this)
        modules(sharedModule)
    }
}