package org.example.demo1.App

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinNavigatorScreenModel
import cafe.adriel.voyager.koin.koinScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.example.demo1.book_list.Presentation.book_details.BookDetailAction
import org.example.demo1.book_list.Presentation.book_details.BookDetailScreenModel
import org.example.demo1.book_list.Presentation.book_details.BookDetailsScreenRoot
import org.example.demo1.book_list.Presentation.book_details.SelectedBookViewModel
import org.example.demo1.book_list.Presentation.book_list.BookListScreenRoot
import org.example.demo1.book_list.Presentation.book_list.BookListViewModel

class BookListScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val selectedBookViewModel =
            navigator.koinNavigatorScreenModel<SelectedBookViewModel>()

        val viewModel = koinScreenModel<BookListViewModel>()

        BookListScreenRoot(
            viewModel = viewModel,
            OnBookClick = { book ->
                selectedBookViewModel.onSelectBook(book)
                navigator.push(BookDetail())
            },
        )
    }
}

class BookDetail : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val selectedBookViewModel =
            navigator.koinNavigatorScreenModel<SelectedBookViewModel>()
        val selectedBook by selectedBookViewModel.selectedBook.collectAsStateWithLifecycle()
        val screenModel = koinScreenModel<BookDetailScreenModel>()

        LaunchedEffect(selectedBook) {
            selectedBook?.let { book ->
                screenModel.onAction(BookDetailAction.OnSelectedBookChange(book))
            }
        }

        BookDetailsScreenRoot(
            screenModel = screenModel,
            onBackClick = {
                navigator.pop()
            },
        )
    }
}
