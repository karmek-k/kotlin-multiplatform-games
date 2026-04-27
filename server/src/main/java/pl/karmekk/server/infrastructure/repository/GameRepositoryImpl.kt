package pl.karmekk.server.infrastructure.repository

import org.jetbrains.exposed.v1.core.ResultRow
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import pl.karmekk.server.domain.model.Game
import pl.karmekk.server.domain.repository.GameRepository
import pl.karmekk.server.infrastructure.database.GamesTable

class GameRepositoryImpl : GameRepository {
    override fun findAll(): List<Game> = transaction {
        GamesTable.selectAll().map { it.toGame() }
    }

    override fun findById(id: Int): Game? = transaction {
        GamesTable.selectAll().where { GamesTable.id eq id }.map { it.toGame() }.firstOrNull()
    }

    private fun ResultRow.toGame() = Game(
        id = this[GamesTable.id],
        titleEnglish = this[GamesTable.titleEnglish],
        titleJapanese = this[GamesTable.titleJapanese],
        platform = this[GamesTable.platform],
        coverUrl = this[GamesTable.coverUrl],
        description = this[GamesTable.description],
        isFavorite = this[GamesTable.isFavorite],
    )
}
