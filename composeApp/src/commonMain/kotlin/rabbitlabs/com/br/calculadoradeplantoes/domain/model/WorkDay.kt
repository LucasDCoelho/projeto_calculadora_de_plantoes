package rabbitlabs.com.br.calculadoradeplantoes.domain.model

import kotlinx.datetime.LocalDate

data class WorkDay(
    val date: LocalDate,
    val type: WorkDayType,
    val startTime: String? = null,
    val endTime: String? = null,
    val isNightShift: Boolean = false,
    val note: String = "",
    val swapWithPartnerName: String? = null,
    val hourlyRateOverride: Double? = null
)
