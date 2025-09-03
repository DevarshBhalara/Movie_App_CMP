package org.movie_app_cmp.project

import android.app.Application
import android.content.Context
import org.koin.android.ext.koin.androidContext
import org.movie_app_cmp.project.di.initKoin

class MovieApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@MovieApplication)
        }
    }


}