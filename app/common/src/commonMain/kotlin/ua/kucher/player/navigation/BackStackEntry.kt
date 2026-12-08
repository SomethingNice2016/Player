package ua.kucher.player.navigation

import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner

internal class BackStackEntry<T : Route>(
    val route: T
) : ViewModelStoreOwner, AutoCloseable {

    override val viewModelStore = ViewModelStore()

    override fun close() {
        viewModelStore.clear()
    }
}