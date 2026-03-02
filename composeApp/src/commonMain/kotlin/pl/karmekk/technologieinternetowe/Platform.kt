package pl.karmekk.technologieinternetowe

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform