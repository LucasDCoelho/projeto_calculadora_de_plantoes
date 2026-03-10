package rabbitlabs.com.br.calculadoradeplantoes

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
