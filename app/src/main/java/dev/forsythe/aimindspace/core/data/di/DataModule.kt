package dev.forsythe.aimindspace.core.data.di

import dev.forsythe.aimindspace.core.data.local.DatastorePreferences
import dev.forsythe.aimindspace.core.data.local.room.db.AppDatabase
import dev.forsythe.aimindspace.core.network.KtorClient
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {
    single { DatastorePreferences(androidContext()) }
    single { AppDatabase.getInstance(androidContext()) }
    single { KtorClient() }

}