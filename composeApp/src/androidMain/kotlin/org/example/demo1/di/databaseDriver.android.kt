package org.example.demo1.di

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import org.example.demo1.AppDatabase
import org.koin.core.component.KoinComponent
import org.koin.core.component.get

actual fun createDatabaseDriver(): SqlDriver = DatabaseDriverFactory().createDriver()

class DatabaseDriverFactory : KoinComponent {
    fun createDriver(): SqlDriver {
        val context: Context = get()
        return AndroidSqliteDriver(AppDatabase.Schema, context, "favorite_books.db")
    }
}