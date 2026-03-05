package org.example.demo1.Core.presentation

import androidx.compose.runtime.Composable
import org.koin.compose.getKoin
import org.koin.core.qualifier.named
import org.koin.core.scope.Scope

object BookNav {
    val scopeName = "BookNavScope"
    val instanceId = "BookNavScopeInstance"

    @Composable
    fun getScope(): Scope {
        val koin = getKoin()
        return koin.getScopeOrNull(instanceId)
            ?: koin.createScope(instanceId, named(scopeName))
    }
}
