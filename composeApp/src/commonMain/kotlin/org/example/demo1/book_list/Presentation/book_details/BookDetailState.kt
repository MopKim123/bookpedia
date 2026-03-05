package org.example.demo1.book_list.Presentation.book_details

import org.example.demo1.book_list.Domain.Model.Book

data class BookDetailState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val book: Book? = null,
)
