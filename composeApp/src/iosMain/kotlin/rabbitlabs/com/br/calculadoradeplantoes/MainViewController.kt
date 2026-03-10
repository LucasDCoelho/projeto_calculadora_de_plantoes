package rabbitlabs.com.br.calculadoradeplantoes

import androidx.compose.ui.window.ComposeUIViewController
import rabbitlabs.com.br.calculadoradeplantoes.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    App()
}