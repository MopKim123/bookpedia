package org.example.demo1.book_list.Presentation.book_list

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.demo1.Core.domain.onError
import org.example.demo1.Core.domain.onSuccess
import org.example.demo1.Core.presentation.toUiText
import org.example.demo1.book_list.Domain.Model.Book
import org.example.demo1.book_list.Domain.Model.BookRepository

class BookListViewModel(
    private val bookRepository: BookRepository,
) : ScreenModel {
    private val cachedBooks = emptyList<Book>()
    private var searchJob: Job? = null
    private var observeFavoriteJob: Job? = null

    private val _state = MutableStateFlow(BookListState())
    val state =
        _state
            .onStart {
                if (cachedBooks.isEmpty()) {
                    observeSearchQuery()
                }
                observeFavoriteBooks()
            }
            .stateIn(
                screenModelScope,
                SharingStarted.WhileSubscribed(5000L),
                _state.value,
            )

    fun onAction(action: BookListAction) {
        when (action) {
            is BookListAction.OnSearchQueryChange -> {
                _state.update {
                    it.copy(searchQuery = action.query)
                }
            }
            is BookListAction.OnBookClick -> {
            }
            is BookListAction.OnTabSelected -> {
                _state.update {
                    it.copy(selectedTabIndex = action.index)
                }
            }
        }
    }

    private fun observeFavoriteBooks() {
        observeFavoriteJob?.cancel()
        observeFavoriteJob = bookRepository
            .getFavoriteBooksFlow()
            .onEach { favoriteBooks ->
                _state.update {
                    it.copy(
                        favoriteBooks = favoriteBooks,
                    )
                }
            }
            .launchIn(screenModelScope)
    }

    private fun observeSearchQuery() {
        state
            .map { it.searchQuery }
            .distinctUntilChanged()
            .debounce { 500L }
            .onEach { query ->
                when {
                    query.isBlank() -> {
                        _state.update {
                            it.copy(
                                errorMessage = null,
                                searchResult = cachedBooks,
                            )
                        }
                    }
                    query.length >= 2 -> {
                        searchJob?.cancel()
                        searchJob = searchBooks(query)
                    }
                }
            }
            .launchIn(screenModelScope)
    }



    private fun searchBooks(query: String) =
        screenModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                )
            }
            bookRepository
                .searchBooks(query)
                .onSuccess { searchResult ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = null,
                            searchResult = searchResult,
                        )
                    }
                }
                .onError { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.toUiText(),
                            searchResult = emptyList(),
                        )
                    }
                }
        }
}
