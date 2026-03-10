package rabbitlabs.com.br.calculadoradeplantoes

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import org.koin.compose.KoinContext
import org.koin.compose.viewmodel.koinViewModel
import rabbitlabs.com.br.calculadoradeplantoes.presentation.calendar.CalendarScreen
import rabbitlabs.com.br.calculadoradeplantoes.presentation.calendar.CalendarViewModel
import rabbitlabs.com.br.calculadoradeplantoes.presentation.theme.ShiftAppTheme

// Paleta Dark Cyan Moderna
private val DarkCyanPrimary = Color(0xFF00B4D8)
private val DarkCyanSecondary = Color(0xFF0077B6)
private val DarkCyanTertiary = Color(0xFF90E0EF)
private val DarkBackground = Color(0xFF03045E)
private val DarkSurface = Color(0xFF023E8A)

private val DarkColorScheme = darkColorScheme(
    primary = DarkCyanPrimary,
    secondary = DarkCyanSecondary,
    tertiary = DarkCyanTertiary,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun App() {
    KoinContext {
        ShiftAppTheme {
            Surface(color = MaterialTheme.colorScheme.background) {
                // Com koin-compose-viewmodel, esta função fica disponível
                val viewModel = koinViewModel<CalendarViewModel>()
                CalendarScreen(viewModel = viewModel)
            }
        }
    }
}
