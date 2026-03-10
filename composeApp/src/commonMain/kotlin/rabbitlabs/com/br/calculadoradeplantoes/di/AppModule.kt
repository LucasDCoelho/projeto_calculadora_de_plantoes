package rabbitlabs.com.br.calculadoradeplantoes.di

import rabbitlabs.com.br.calculadoradeplantoes.data.repository.WorkDayRepositoryImpl
import rabbitlabs.com.br.calculadoradeplantoes.domain.repository.WorkDayRepository
import rabbitlabs.com.br.calculadoradeplantoes.data.repository.UserConfigRepositoryImpl
import rabbitlabs.com.br.calculadoradeplantoes.domain.repository.UserConfigRepository
import rabbitlabs.com.br.calculadoradeplantoes.domain.usecase.CalculateSalaryUseCase
import rabbitlabs.com.br.calculadoradeplantoes.domain.usecase.GetWorkDaysUseCase
import rabbitlabs.com.br.calculadoradeplantoes.presentation.calendar.CalendarViewModel
import org.koin.core.module.Module
import org.koin.dsl.module

val commonModule = module {
    single<WorkDayRepository> { WorkDayRepositoryImpl(get()) }
    single<UserConfigRepository> { UserConfigRepositoryImpl(get()) }
    
    factory { GetWorkDaysUseCase(get(), get()) }
    factory { CalculateSalaryUseCase() }
    
    factory { CalendarViewModel(get()) }
}

expect val platformModule: Module
