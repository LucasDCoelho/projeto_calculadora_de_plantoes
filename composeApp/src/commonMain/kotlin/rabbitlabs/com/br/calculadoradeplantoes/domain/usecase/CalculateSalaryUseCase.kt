package rabbitlabs.com.br.calculadoradeplantoes.domain.usecase

import rabbitlabs.com.br.calculadoradeplantoes.domain.model.SalaryEstimate
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.UserConfig
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDay
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDayType

class CalculateSalaryUseCase {
    operator fun invoke(workDays: List<WorkDay>, config: UserConfig): SalaryEstimate {
        var totalHours = 0
        var nightHours = 0
        var overtimeHours = 0

        workDays.forEach { day ->
            when (day.type) {
                WorkDayType.WORK, WorkDayType.SWAP_IN -> {
                    val hours = 12
                    totalHours += hours
                    if (day.isNightShift) {
                        nightHours += 7
                    }
                    if (day.type == WorkDayType.SWAP_IN) {
                        overtimeHours += hours
                    }
                }
                else -> {}
            }
        }

        val baseSalary = config.baseSalary
        val hourlyRate = if (config.hourlyRate > 0) config.hourlyRate else (baseSalary / 220.0)
        
        val nightShiftBonus = nightHours * hourlyRate * (config.nightShiftBonusPercent / 100.0)
        val overtimeAmount = overtimeHours * hourlyRate * (1 + config.overtimePercent / 100.0)
        
        val totalGross = baseSalary + nightShiftBonus + overtimeAmount

        return SalaryEstimate(
            baseSalary = baseSalary,
            overtimeAmount = overtimeAmount,
            nightShiftBonusAmount = nightShiftBonus,
            totalGross = totalGross,
            totalHoursWorked = totalHours,
            totalNightHours = nightHours
        )
    }
}
