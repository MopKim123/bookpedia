package org.example.demo1.Core.presentation.composable

import org.koin.core.component.KoinComponent
import org.koin.core.qualifier.named
import org.koin.core.scope.Scope

object SharedBookScope : KoinComponent {
    val scope: Scope
        get() {
            val koin = getKoin() // from KoinComponent
            return koin.getScopeOrNull("SelectedBookVM")
                ?: koin.createScope("SelectedBookVM", named("SharedBooksScope"))
        }
}

inline fun <reified T : Any> sharedViewModel(): T = SharedBookScope.scope.get()

// @Composable
// private inline fun <reified T: ViewModel> NavBackStackEntry.sharedKoinViewModel(
//    navController: NavController,
// ): T {
//    val navGraphRoute = destination.parent?.route ?: return koinViewModel<T>()
//    val parentEntry = remember(this) {
//        navController.getBackStackEntry(navGraphRoute)
//    }
//
//    return koinViewModel(
//        viewModelStoreOwner = parentEntry,
//    )
// }
