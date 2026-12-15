import androidx.compose.ui.window.ComposeUIViewController
import org.koin.core.context.startKoin
import platform.UIKit.UIViewController
import ua.kucher.player.App
import ua.kucher.player.mainModule

fun MainViewController(): UIViewController {
    startKoin {
        modules(mainModule)
    }
    return ComposeUIViewController {
        App()
    }
}