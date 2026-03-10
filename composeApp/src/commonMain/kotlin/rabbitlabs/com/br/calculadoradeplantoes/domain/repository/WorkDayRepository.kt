package rabbitlabs.com.br.calculadoradeplantoes.domain.repository

import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDay
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface WorkDayRepository {
    fun getWorkDays(start: LocalDate, end: LocalDate): Flow<List<WorkDay>>
    suspend fun saveWorkDay(workDay: WorkDay)
    suspend fun deleteWorkDay(date: LocalDate)
    suspend fun clearAll()
}
