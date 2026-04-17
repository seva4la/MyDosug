package com.example.mydosug

import android.app.Application
import com.example.mydosug.di.regModule
import com.example.mydosug.di.appModule
import com.example.mydosug.di.authModule
import com.example.mydosug.di.profileModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(appModule, regModule, authModule, profileModule)
        }
    }
}