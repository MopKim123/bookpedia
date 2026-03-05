package org.example.demo1.di

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import org.example.demo1.AppDatabase

actual fun createDatabaseDriver(): SqlDriver =
    NativeSqliteDriver(AppDatabase.Schema, "favorite_books.db")