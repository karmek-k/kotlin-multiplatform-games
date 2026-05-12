package pl.karmekk.server.infrastructure.database

import org.jetbrains.exposed.v1.core.Table

object GamesTable : Table("games") {
    val id = integer("id").autoIncrement()
    val titleJapanese = varchar("titleJapanese", 256)
    val titleEnglish = varchar("titleEnglish", 256)
    val platform = varchar("platform", 256)
    val coverUrl = varchar("coverUrl", 256)
    val description = text("description")
    val isFavorite = bool("isFavorite").default(false)

    override val primaryKey = PrimaryKey(id)
}
