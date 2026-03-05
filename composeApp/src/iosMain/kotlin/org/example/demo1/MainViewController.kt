package org.example.demo1

import androidx.compose.ui.window.ComposeUIViewController
import org.example.demo1.di.initKoin

fun MainViewController() =
    ComposeUIViewController(
        configure = {
            initKoin()
        },
    ) { App() }
