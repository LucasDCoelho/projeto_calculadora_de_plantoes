package rabbitlabs.com.br.calculadoradeplantoes.di

import org.koin.core.module.Module
import org.koin.dsl.module
import rabbitlabs.com.br.calculadoradeplantoes.data.local.DatabaseDriverFactory
import rabbitlabs.com.br.calculadoradeplantoes.database.AppDatabase

actual val platformModule: Module = module {
    single { DatabaseDriverFactory(get()) }
    single { 
        val driver = get<DatabaseDriverFactory>().createDriver()
        AppDatabase(driver)
    }
}
