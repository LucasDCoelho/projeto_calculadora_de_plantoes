package rabbitlabs.com.br.calculadoradeplantoes.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import rabbitlabs.com.br.calculadoradeplantoes.database.AppDatabase
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDay
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDayType
import rabbitlabs.com.br.calculadoradeplantoes.domain.repository.WorkDayRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate

class WorkDayRepositoryImpl(db: AppDatabase) : WorkDayRepository {
    private val queries = db.appDatabaseQueries

    override fun getWorkDays(start: LocalDate, end: LocalDate): Flow<List<WorkDay>> {
        return queries.getWorkDaysInRange(start.toString(), end.toString())
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list ->
                list.map { entity ->
                    WorkDay(
                        date = LocalDate.parse(entity.date),
                        type = WorkDayType.valueOf(entity.type),
                        startTime = entity.startTime,
                        endTime = entity.endTime,
                        isNightShift = entity.isNightShift ?: false,
                        note = entity.note ?: "",
                        swapWithPartnerName = entity.partnerName
                    )
                }
            }
    }

    override suspend fun saveWorkDay(workDay: WorkDay) {
        queries.insertWorkDay(
            date = workDay.date.toString(),
            type = workDay.type.name,
            startTime = workDay.startTime,
            endTime = workDay.endTime,
            isNightShift = workDay.isNightShift,
            note = workDay.note,
            partnerName = workDay.swapWithPartnerName
        )
    }

    override suspend fun deleteWorkDay(date: LocalDate) {
        queries.deleteWorkDay(date.toString())
    }

    override suspend fun clearAll() {
        queries.clearAll()
    }
}
