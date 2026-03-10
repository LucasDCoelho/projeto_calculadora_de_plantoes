package rabbitlabs.com.br.calculadoradeplantoes.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object ShiftColors {
    val Background = Color(0xFF121212) // Cinza chumbo escuro
    val Surface = Color(0xFF1E1E1E)
    val OnBackground = Color(0xFFE0E0E0) // Off-white
    val OnSurface = Color(0xFFE0E0E0)

    // Semântica de Cores Imediata
    val Trabalho = Color(0xFFFF8A65)      // Laranja/Vermelho pastel
    val Folga = Color(0xFF64B5F6)         // Azul suave
    val Troca = Color(0xFFFFF176)         // Amarelo suave
    val TextoTrabalho = Color(0xFF212121) // Contraste escuro
}

@Composable
fun ShiftAppTheme(content: @Composable () -> Unit) {
    val colorScheme = darkColorScheme(
        primary = ShiftColors.Trabalho,
        secondary = ShiftColors.Folga,
        tertiary = ShiftColors.Troca,
        background = ShiftColors.Background,
        surface = ShiftColors.Surface,
        onBackground = ShiftColors.OnBackground,
        onSurface = ShiftColors.OnSurface
    )

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
