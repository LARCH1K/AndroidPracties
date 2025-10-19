package com.example.androidpracties.di

import com.example.androidpracties.Teams
import org.koin.dsl.module
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack

val mainModule = module {
    single { TopLevelBackStack<Route>(Teams) }
}

