package dev.forsythe.aimindspace.core.data.local.room.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import dev.forsythe.aimindspace.core.data.local.room.entities.ExampleDao
import dev.forsythe.aimindspace.core.data.local.room.entities.ExampleEntity

@Database(
        entities = [ExampleEntity::class,],
        version = 1,
        exportSchema = false

)
abstract class AppDatabase : RoomDatabase(){

    abstract fun exampleDao(): ExampleDao

    companion object {
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            synchronized(this) {
                var instance = INSTANCE
                if (instance == null) {
                    instance = Room.databaseBuilder(
                            context.applicationContext,
                            AppDatabase::class.java,
                            "database"
                    )
                        .fallbackToDestructiveMigration(true)
                        .build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }


    fun clearDatabase() {
        this.clearAllTables()
    }


}