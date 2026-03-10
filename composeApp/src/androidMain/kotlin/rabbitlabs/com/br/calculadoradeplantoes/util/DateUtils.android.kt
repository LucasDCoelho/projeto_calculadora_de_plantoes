package rabbitlabs.com.br.calculadoradeplantoes.util

import java.time.format.DateTimeFormatter
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toJavaLocalDate

actual fun formatLocalDate(date: LocalDate, pattern: String): String {
    val formatter = DateTimeFormatter.ofPattern(pattern)
    return date.toJavaLocalDate().format(formatter)
}
