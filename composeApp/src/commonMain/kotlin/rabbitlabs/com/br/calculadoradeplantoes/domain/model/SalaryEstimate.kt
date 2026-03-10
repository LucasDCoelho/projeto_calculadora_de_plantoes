package rabbitlabs.com.br.calculadoradeplantoes.domain.model

data class SalaryEstimate(
    val baseSalary: Double,
    val overtimeAmount: Double,
    val nightShiftBonusAmount: Double,
    val totalGross: Double,
    val totalHoursWorked: Int,
    val totalNightHours: Int
)
