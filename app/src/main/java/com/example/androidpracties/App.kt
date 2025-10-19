package com.example.androidpracties

import android.app.Application
import com.example.androidpracties.di.mainModule
import com.example.androidpracties.di.networkModule
import com.example.androidpracties.teams.di.teamsFeatureModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@App)
            modules(mainModule, networkModule, teamsFeatureModule)
        }
    }
}