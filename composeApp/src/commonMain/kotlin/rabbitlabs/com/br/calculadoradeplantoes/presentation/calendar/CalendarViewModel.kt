package rabbitlabs.com.br.calculadoradeplantoes.presentation.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import rabbitlabs.com.br.calculadoradeplantoes.domain.model.WorkDay
import rabbitlabs.com.br.calculadoradeplantoes.domain.usecase.GetWorkDaysUseCase
import rabbitlabs.com.br.calculadoradeplantoes.util.DateUtils
import kotlinx.coroutines.flow.*
import kotlinx.datetime.LocalDate

data class CalendarUiState(
    val selectedMonth: LocalDate = DateUtils.getToday(),
    val days: List<WorkDay> = emptyList(),
    val isLoading: Boolean = false
)

class CalendarViewModel(
    private val getWorkDaysUseCase: GetWorkDaysUseCase
) : ViewModel() {

    private val _selectedMonth = MutableStateFlow(DateUtils.getStartOfMonth(DateUtils.getToday()))
    val uiState: StateFlow<CalendarUiState> = _selectedMonth
        .flatMapLatest { month ->
            val start = DateUtils.getStartOfMonth(month)
            val end = DateUtils.getEndOfMonth(month)
            getWorkDaysUseCase(start, end).map { days ->
                CalendarUiState(selectedMonth = month, days = days)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = CalendarUiState()
        )

    fun onMonthChange(newMonth: LocalDate) {
        _selectedMonth.value = newMonth
    }

    fun nextMonth() {
        val current = _selectedMonth.value
        _selectedMonth.value = if (current.monthNumber == 12) {
            LocalDate(current.year + 1, 1, 1)
        } else {
            LocalDate(current.year, current.monthNumber + 1, 1)
        }
    }

    fun previousMonth() {
        val current = _selectedMonth.value
        _selectedMonth.value = if (current.monthNumber == 1) {
            LocalDate(current.year - 1, 12, 1)
        } else {
            LocalDate(current.year, current.monthNumber - 1, 1)
        }
    }
}
