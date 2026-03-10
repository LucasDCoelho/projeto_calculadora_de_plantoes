package rabbitlabs.com.br.calculadoradeplantoes.local

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import atlantatecnologia.com.br.calculadoradeplantoes.database.AppDatabase

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(AppDatabase.Schema, "plantoes.db")
    }
}
