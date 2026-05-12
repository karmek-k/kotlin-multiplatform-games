package pl.karmekk.server.infrastructure.database

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import java.io.File

@Serializable
private data class SerializedGame(
    val titleJapanese: String,
    val titleEnglish: String,
    val platform: String,
    val coverUrl: String,
    val description: String,
)

object DatabaseFactory {
    fun init() {
        Database.connect("jdbc:sqlite:games.db", driver = "org.sqlite.JDBC")

        val json = File("data/games.json").readText()
        val games = Json.decodeFromString<List<SerializedGame>>(json)

        transaction {
            SchemaUtils.create(GamesTable)

            if (GamesTable.selectAll().count() == 0L) {
                games.forEach { game ->
                    GamesTable.insert {
                        it[titleEnglish] = game.titleEnglish
                        it[titleJapanese] = game.titleJapanese
                        it[platform] = game.platform
                        it[coverUrl] = "http://localhost:8080/covers/${game.coverUrl}"
                        it[description] = game.description
                        it[isFavorite] = false
                    }
                }
            }
        }
    }
}
