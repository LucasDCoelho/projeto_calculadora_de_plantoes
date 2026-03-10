package rabbitlabs.com.br.calculadoradeplantoes.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToOneOrNull
import rabbitlabs.com.br.calculadoradeplantoes.database.AppDatabase
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.ShiftPattern
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.UserConfig
import rabbitlabs.com.br.calculadoradeplantoes.domain.repository.UserConfigRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.LocalDate

class UserConfigRepositoryImpl(db: AppDatabase) : UserConfigRepository {
    private val queries = db.appDatabaseQueries

    override fun getUserConfig(): Flow<UserConfig> {
        return queries.getUserConfig()
            .asFlow()
            .mapToOneOrNull(Dispatchers.IO)
            .map { entity ->
                entity?.let {
                    UserConfig(
                        baseSalary = it.baseSalary,
                        hourlyRate = it.hourlyRate,
                        nightShiftBonusPercent = it.nightShiftBonus,
                        overtimePercent = it.overtimePercent,
                        shiftPattern = ShiftPattern.valueOf(it.shiftPattern),
                        firstShiftDate = it.firstShiftDate?.let { date -> LocalDate.parse(date) },
                        isPremium = it.isPremium ?: false
                    )
                } ?: UserConfig()
            }
    }

    override suspend fun updateUserConfig(config: UserConfig) {
        queries.insertUserConfig(
            baseSalary = config.baseSalary,
            hourlyRate = config.hourlyRate,
            nightShiftBonus = config.nightShiftBonusPercent,
            overtimePercent = config.overtimePercent,
            shiftPattern = config.shiftPattern.name,
            firstShiftDate = config.firstShiftDate?.toString(),
            isPremium = config.isPremium
        )
    }
}
