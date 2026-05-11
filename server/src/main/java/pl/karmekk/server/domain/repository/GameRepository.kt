package pl.karmekk.server.domain.repository

import pl.karmekk.server.domain.model.Game

interface GameRepository {
    fun findAll(): List<Game>
    fun findById(id: Int): Game?
    fun toggleFavorite(id: Int): Boolean?
}
