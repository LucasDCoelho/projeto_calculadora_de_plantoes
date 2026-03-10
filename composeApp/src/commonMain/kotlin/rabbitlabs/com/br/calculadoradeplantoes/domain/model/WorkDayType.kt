package rabbitlabs.com.br.calculadoradeplantoes.domain.model

enum class WorkDayType {
    WORK,      // Plantão normal
    REST,      // Folga programada
    SWAP_OUT,  // Troca (Eu dei o plantão para alguém) - Folga extra
    SWAP_IN,   // Troca (Eu peguei o plantão de alguém) - Trabalho extra
    LEAVE,     // Licença/Afastamento
    VACATION   // Férias
}
