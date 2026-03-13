package pl.karmekk.technologieinternetowe.domain.model

enum class Platform {
    PC98,
    WINDOWS;

    fun getName(): String = when (this) {
        PC98 -> "PC-98"
        WINDOWS -> "Windows"
    }
}