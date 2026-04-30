package dev.forsythe.aimindspace.app

import android.app.Application
import dev.forsythe.aimindspace.core.data.di.dataModule
import dev.forsythe.aimindspace.core.data.di.repoModule
import dev.forsythe.aimindspace.core.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import timber.log.Timber

class AiMindSpaceApp : Application() {
    override fun onCreate() {
        super.onCreate()


        //initialize timber logging
        Timber.plant(Timber.DebugTree())

        //initialize koin
        startKoin {
            androidLogger()
            androidContext(this@AiMindSpaceApp)
            modules(
                    viewModelModule, dataModule, repoModule
            )
        }

    }
}