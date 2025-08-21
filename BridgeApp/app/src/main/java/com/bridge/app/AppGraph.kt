package com.bridge.app

import android.content.Context
import com.bridge.app.data.AppDatabase
import com.bridge.app.data.Repository

object AppGraph {
    @Volatile private var database: AppDatabase? = null
    @Volatile private var repository: Repository? = null

    fun provideDatabase(context: Context): AppDatabase {
        return database ?: synchronized(this) {
            database ?: AppDatabase.build(context).also { database = it }
        }
    }

    fun provideRepository(context: Context): Repository {
        return repository ?: synchronized(this) {
            repository ?: Repository(context.applicationContext, provideDatabase(context)).also { repository = it }
        }
    }
}

