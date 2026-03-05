package org.example.demo1.di

import org.example.demo1.AppDatabase
import org.example.demo1.Core.data.HttpClientFactory
import org.example.demo1.book_list.Data.network.KtorRemoteBookDataSource
import org.example.demo1.book_list.Data.network.RemoteBookDataSource
import org.example.demo1.book_list.Data.repository.DefaultBookRepository
import org.example.demo1.book_list.Domain.Model.BookRepository
import org.example.demo1.book_list.Presentation.book_details.BookDetailScreenModel
import org.example.demo1.book_list.Presentation.book_details.SelectedBookViewModel
import org.example.demo1.book_list.Presentation.book_list.BookListViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule =
    module {
        single { HttpClientFactory.create(get()) }
        singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()
        singleOf(::DefaultBookRepository).bind<BookRepository>()

        single { AppDatabase(createDatabaseDriver()).bookQueries }

        factory { BookListViewModel(get()) }
        factory { BookDetailScreenModel(get()) }
        factory { SelectedBookViewModel() }
    }
