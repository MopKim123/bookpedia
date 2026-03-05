package org.example.demo1.book_list.Presentation.book_details

import org.example.demo1.book_list.Domain.Model.Book

sealed interface BookDetailAction {
    data object OnBackClick : BookDetailAction

    data object OnFavoriteClick : BookDetailAction

    data class OnSelectedBookChange(val book: Book) : BookDetailAction
}
