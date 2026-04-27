package pl.karmekk.server

import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.http.content.staticFiles
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import kotlinx.serialization.json.Json
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.select
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import java.io.File

fun main() {
    Database.connect("jdbc:h2:mem:test;DB_CLOSE_DELAY=-1", driver = "org.h2.Driver")

    val json = File("data/games.json").readText()
    val gamesSrc = Json.decodeFromString<List<SerializedGame>>(json)

    transaction {
        SchemaUtils.create(Games)

        gamesSrc.forEach { game ->
            Games.insert {
                it[titleEnglish] = game.titleEnglish
                it[titleJapanese] = game.titleJapanese
                it[platform] = game.platform
                it[coverUrl] = "http://localhost:8080/covers/${game.coverUrl}"
                it[description] = game.description
            }
        }
    }

    embeddedServer(Netty, port = 8080) {
        install(ContentNegotiation) {
            json()
        }
        routing {
            staticFiles("/covers", File("data/covers"))

            get("/") {
                call.respondText("幻想郷へようこそ")
            }

            get("/hello/{name}") {
                val name = call.parameters["name"] ?: "unknown"

                call.respond(mapOf("message" to "Hello, $name"))
            }

            get("/games") {
                // TODO dto
                val games = transaction {
                    Games.selectAll().map {
                        mapOf(
                            "id" to it[Games.id].toString(),
                            "titleEnglish" to it[Games.titleEnglish],
                            "titleJapanese" to it[Games.titleJapanese],
                            "platform" to it[Games.platform],
                            "coverUrl" to it[Games.coverUrl],
                        )
                    }
                }

                call.respond(games)
            }

            get("/games/{id}") {
                val id = call.parameters["id"]?.toInt() ?: -1

                val games = transaction {
                    Games.selectAll().where { Games.id eq id }.map {
                        mapOf(
                            "id" to it[Games.id].toString(),
                            "titleEnglish" to it[Games.titleEnglish],
                            "titleJapanese" to it[Games.titleJapanese],
                            "platform" to it[Games.platform],
                            "coverUrl" to it[Games.coverUrl],
                            "description" to it[Games.description],
                        )
                    }
                }

                if (games.isEmpty()) {
                    call.respond(HttpStatusCode.NotFound)
                    return@get
                }

                call.respond(games[0])
            }
        }
    }.start(wait = true)
}