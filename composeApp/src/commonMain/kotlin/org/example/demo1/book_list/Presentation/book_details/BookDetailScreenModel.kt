package org.example.demo1.book_list.Presentation.book_details

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.demo1.Core.domain.onSuccess
import org.example.demo1.book_list.Domain.Model.BookRepository

class BookDetailScreenModel(
    private val bookRepository: BookRepository,
) : ScreenModel {
    private val _state = MutableStateFlow(BookDetailState())
    val state = _state
            .asStateFlow()
            .stateIn(
                screenModelScope,
                SharingStarted.WhileSubscribed(5000L),
                _state.value,
            )

    fun onAction(action: BookDetailAction) {
        when (action) {
            is BookDetailAction.OnFavoriteClick -> {
                screenModelScope.launch {
                    if(state.value.isFavorite){
                        bookRepository.deleteFromFavorites(state.value.book?.id ?: return@launch)
                    } else {
                        state.value.book?.let { book ->
                            bookRepository.markAsFavorite(book)
                        }
                    }
                }
            }
            is BookDetailAction.OnSelectedBookChange -> {
                _state.value =
                    _state.value.copy(
                        book = action.book,
                        isLoading = false,
                    )
                observeFavoriteStatus(action.book.id)
                fetchBookDescription(action.book.id)
            }
            else -> Unit
        }
    }

    private fun observeFavoriteStatus(bookId: String) {
        screenModelScope.launch {
            bookRepository
                .isFavoriteBook(bookId)
                .onEach { isFavorite ->
                    _state.update { it.copy(isFavorite = isFavorite) }
                }
                .launchIn(screenModelScope)
        }
    }

    private fun fetchBookDescription(bookId: String) {
        _state.update { it.copy(isLoading = true) }
        screenModelScope.launch {
            bookRepository
                .getBookDescription(bookId)
                .onSuccess { description ->
                    _state.update {
                        it.copy(
                            book = it.book?.copy(description = description),
                            isLoading = false,
                        )
                    }
                }
        }
    }
}
