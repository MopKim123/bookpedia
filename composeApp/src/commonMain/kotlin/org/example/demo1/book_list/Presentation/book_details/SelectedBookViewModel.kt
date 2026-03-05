package org.example.demo1.book_list.Presentation.book_details

import cafe.adriel.voyager.core.model.ScreenModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.example.demo1.book_list.Domain.Model.Book

class SelectedBookViewModel : ScreenModel {
    private val _selectedBook = MutableStateFlow<Book?>(null)
    val selectedBook = _selectedBook.asStateFlow()

    fun onSelectBook(book: Book?) {
        _selectedBook.value = book
        println("_selectedBook: ${_selectedBook.value}")
    }
}
