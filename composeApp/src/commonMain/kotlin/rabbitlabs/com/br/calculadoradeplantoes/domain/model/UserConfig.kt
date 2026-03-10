package rabbitlabs.com.br.calculadoradeplantoes.domain.model

import kotlinx.datetime.LocalDate

data class UserConfig(
    val baseSalary: Double = 0.0,
    val hourlyRate: Double = 0.0,
    val nightShiftBonusPercent: Double = 20.0,
    val overtimePercent: Double = 50.0,
    val shiftPattern: ShiftPattern = ShiftPattern.S12X36,
    val firstShiftDate: LocalDate? = null,
    val isPremium: Boolean = false
)
