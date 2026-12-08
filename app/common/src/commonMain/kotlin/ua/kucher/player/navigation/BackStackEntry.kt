package ua.kucher.player.navigation

import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import ua.kucher.player.core.ui.presenter.PresenterStore
import ua.kucher.player.core.ui.presenter.PresenterStoreOwner

internal class BackStackEntry<T : Route>(
    val route: T
) : PresenterStoreOwner, ViewModelStoreOwner, AutoCloseable {

    override val presenterStore = PresenterStore()

    override val viewModelStore = ViewModelStore()

    override fun close() {
        presenterStore.clear()
        viewModelStore.clear()
    }
}