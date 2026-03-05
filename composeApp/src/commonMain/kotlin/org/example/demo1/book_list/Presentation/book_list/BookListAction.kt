package org.example.demo1.book_list.Presentation.book_list

import org.example.demo1.book_list.Domain.Model.Book

sealed interface BookListAction {
    data class OnSearchQueryChange(val query: String) : BookListAction

    data class OnBookClick(val book: Book) : BookListAction

    data class OnTabSelected(val index: Int) : BookListAction
}
