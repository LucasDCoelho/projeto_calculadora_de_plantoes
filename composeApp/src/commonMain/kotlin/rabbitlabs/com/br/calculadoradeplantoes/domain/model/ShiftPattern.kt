package rabbitlabs.com.br.calculadoradeplantoes.domain.model

enum class ShiftPattern(val label: String, val workHours: Int, val restHours: Int) {
    S12X36("12x36", 12, 36),
    S24X48("24x48", 24, 48),
    S24X72("24x72", 24, 72),
    S5X2("5x2", 8, 0),
    CUSTOM("Personalizado", 0, 0)
}
