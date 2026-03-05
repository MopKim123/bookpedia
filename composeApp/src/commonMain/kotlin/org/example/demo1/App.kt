package org.example.demo1

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.FadeTransition
import cafe.adriel.voyager.transitions.SlideTransition
import org.example.demo1.App.BookListScreen
import org.example.demo1.App.CustomTransition

@Composable
@Preview
fun App() {
    MaterialTheme {
        Navigator(BookListScreen()) { navigator ->
            SlideTransition(navigator)

//            CustomTransition(
//                navigator = navigator,
//                content = { screen ->
//                    screen.Content()
//                },
//                modifier = Modifier.fillMaxSize()
//            )
        }

//        val viewModel = koinViewModel<BookListViewModel>()
//        BookListScreenRoot(
//            viewModel = viewModel,
//            OnBookClick = { /* Handle book click */ }
//        )
    }
}
