package rabbitlabs.com.br.calculadoradeplantoes.util

import kotlinx.datetime.*

expect fun formatLocalDate(date: LocalDate, pattern: String): String

object DateUtils {
    fun getToday(): LocalDate {
        return Clock.System.todayIn(TimeZone.currentSystemDefault())
    }

    fun getStartOfMonth(date: LocalDate): LocalDate {
        return LocalDate(date.year, date.month, 1)
    }

    fun getEndOfMonth(date: LocalDate): LocalDate {
        val nextMonth = if (date.month == Month.DECEMBER) {
            LocalDate(date.year + 1, Month.JANUARY, 1)
        } else {
            LocalDate(date.year, date.month.number + 1, 1)
        }
        return nextMonth.minus(1, DateTimeUnit.DAY)
    }

    fun getDaysInMonth(date: LocalDate): List<LocalDate> {
        val start = getStartOfMonth(date)
        val end = getEndOfMonth(date)
        val days = mutableListOf<LocalDate>()
        var current = start
        while (current <= end) {
            days.add(current)
            current = current.plus(1, DateTimeUnit.DAY)
        }
        return days
    }
    
    fun LocalDate.formatBR(): String {
        return "${this.dayOfMonth.toString().padStart(2, '0')}/${this.month.number.toString().padStart(2, '0')}/${this.year}"
    }
}
