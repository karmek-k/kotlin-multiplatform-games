package pl.karmekk.server

import org.jetbrains.exposed.v1.core.Table

const val MAX_VARCHAR_LENGTH = 256

object Games : Table("games") {
    val id = integer("id").autoIncrement()
    val titleJapanese = varchar("titleJapanese", MAX_VARCHAR_LENGTH)
    val titleEnglish = varchar("titleEnglish", MAX_VARCHAR_LENGTH)
    val platform = varchar("platform", MAX_VARCHAR_LENGTH)
    val coverUrl = varchar("coverUrl", MAX_VARCHAR_LENGTH)
    val description = text("description")
    val isFavorite = bool("isFavorite")
}
