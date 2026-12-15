package ua.kucher.player.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList

@Composable
internal inline fun <reified T : Route> rememberRouter(
    noinline startRoute: () -> T,
): Router<T> {

    val router = rememberSaveable(
        saver = Router.Saver(startRoute),
        init = { Router(startRoute) }
    )

    DisposableEffect(router) {
        onDispose {
            router.clear()
        }
    }

    return router
}

internal class Router<T : Route> private constructor(
    private val startRoute: () -> T,
    restoredRoutes: List<T>?
) {

    companion object {
        inline fun <reified T : Route> Saver(
            noinline startRoute: () -> T
        ) = Saver<Router<T>, List<String>>(
            save = { navigator ->
                navigator.backStack.serialize()
            },
            restore = { routes ->
                Router(startRoute, routes.deserialize())
            }
        )
    }

    constructor(startRoute: () -> T) : this(startRoute, null)

    private val entries = LinkedHashMap<String, BackStackEntry<T>>()

    val backStack: List<T>
        field: SnapshotStateList<T> = mutableStateListOf<T>()

    val currentRoute: T
        get() = backStack.last()

    init {
        val routes = restoredRoutes ?: listOf(startRoute())
        routes.forEach(::pushInternal)
    }

    fun getEntry(route: T): BackStackEntry<T> =
        entries.getOrPut(route.id) {
            BackStackEntry(route)
        }

    fun navigate(route: T) {
        pushInternal(route)
    }

    fun navigateBack() {
        if (backStack.size <= 1)
            reset(startRoute())
        else
            removeLastEntry()
    }

    fun clear() {
        while (backStack.isNotEmpty()) {
            removeLastEntry()
        }
    }

    fun reset(route: T) {
        clear()
        navigate(route)
    }

    private fun pushInternal(route: T) {
        entries[route.id] = BackStackEntry(route)
        backStack.add(route)
    }

    private fun removeEntry(index: Int) {
        val route = backStack.removeAt(index)
        entries.remove(route.id)?.close()
    }

    private fun removeLastEntry() {
        val route = backStack.removeAt(backStack.lastIndex)
        entries.remove(route.id)?.close()
    }
}

