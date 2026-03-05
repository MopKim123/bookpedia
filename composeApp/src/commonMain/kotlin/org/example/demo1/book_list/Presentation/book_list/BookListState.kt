package org.example.demo1.book_list.Presentation.book_list

import org.example.demo1.Core.presentation.UiText
import org.example.demo1.book_list.Domain.Model.Book

data class BookListState(
    val searchQuery: String = "Kotlin",
    val searchResult: List<Book> = emptyList(),
    val favoriteBooks: List<Book> = emptyList(),
    val isLoading: Boolean = true,
    val selectedTabIndex: Int = 0,
    val errorMessage: UiText? = null,
)
