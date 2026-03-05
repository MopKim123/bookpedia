package org.example.demo1.App

import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.core.stack.StackEvent
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.ScreenTransition
import cafe.adriel.voyager.transitions.ScreenTransitionContent

@Composable
fun CustomTransition(
    navigator: Navigator,
    modifier: Modifier = Modifier,
    content: ScreenTransitionContent
) {
//    ScreenTransition(
//        navigator = navigator,
//        modifier = modifier,
//        content = content,
//        transition = {
//            val (initialScale, targetScale) = when (navigator.lastEvent) {
//                StackEvent.Pop -> 1f to 1.1f
//                else -> 0.9f to 1f
//            }
//
//            scaleIn(initialScale = initialScale) togetherWith scaleOut(targetScale = targetScale)
//        }
//    )

    ScreenTransition(
        navigator = navigator,
        modifier = modifier,
        content = content,
        transition = {
            when (navigator.lastEvent) {
                StackEvent.Pop -> {
                    // Slide transition when pushing
                    slideInHorizontally(initialOffsetX = { -it / 4 }) togetherWith
                            slideOutHorizontally(targetOffsetX = { it })
                }
                else -> {
                    // Scale transition when popping
                    scaleIn(initialScale = 0.8f) togetherWith scaleOut(targetScale = 1.1f)
                }
            }
        }
    )
}
