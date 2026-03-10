package rabbitlabs.com.br.calculadoradeplantoes.domain.usecase

import rabbitlabs.com.br.calculadoradeplantoes.domain.model.ShiftPattern
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.UserConfig
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDay
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDayType
import rabbitlabs.com.br.calculadoradeplantoes.domain.repository.UserConfigRepository
import rabbitlabs.com.br.calculadoradeplantoes.domain.repository.WorkDayRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.datetime.*

class GetWorkDaysUseCase(
    private val workDayRepository: WorkDayRepository,
    private val userConfigRepository: UserConfigRepository
) {
    operator fun invoke(start: LocalDate, end: LocalDate): Flow<List<WorkDay>> {
        return combine(
            workDayRepository.getWorkDays(start, end),
            userConfigRepository.getUserConfig()
        ) { manualDays, config ->
            generateDays(start, end, manualDays, config)
        }
    }

    private fun generateDays(
        start: LocalDate,
        end: LocalDate,
        manualDays: List<WorkDay>,
        config: UserConfig
    ): List<WorkDay> {
        val days = mutableListOf<WorkDay>()
        var current = start
        val manualDaysMap = manualDays.associateBy { it.date }

        while (current <= end) {
            val manualDay = manualDaysMap[current]
            if (manualDay != null) {
                days.add(manualDay)
            } else {
                val generatedType = calculateDefaultType(current, config)
                days.add(WorkDay(date = current, type = generatedType))
            }
            current = try {
                current.plus(1, DateTimeUnit.DAY)
            } catch (e: Exception) {
                break
            }
        }
        return days
    }

    private fun calculateDefaultType(date: LocalDate, config: UserConfig): WorkDayType {
        val firstDate = config.firstShiftDate ?: return WorkDayType.REST
        
        val daysBetween = date.toEpochDays() - firstDate.toEpochDays()
        if (daysBetween < 0) return WorkDayType.REST

        return when (config.shiftPattern) {
            ShiftPattern.S12X36 -> {
                if (daysBetween % 2 == 0) WorkDayType.WORK else WorkDayType.REST
            }
            ShiftPattern.S24X48 -> {
                if (daysBetween % 3 == 0) WorkDayType.WORK else WorkDayType.REST
            }
            ShiftPattern.S24X72 -> {
                if (daysBetween % 4 == 0) WorkDayType.WORK else WorkDayType.REST
            }
            else -> WorkDayType.REST
        }
    }
}
