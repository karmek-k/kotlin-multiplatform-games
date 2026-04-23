package pl.karmekk.server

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
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import java.io.File

fun main() {
    Database.connect("jdbc:h2:mem:test;DB_CLOSE_DELAY=-1", driver = "org.h2.Driver")

    transaction {
        SchemaUtils.create(Games)

//        TODO if (Games.selectAll().count() == 0L) {
        Games.insert {
//            it[id] = "th01"
            it[titleEnglish] = "Highly Responsive to Prayers"
            it[titleJapanese] = "東方靈異伝"
            it[platform] = "PC98"
            it[coverUrl] = "http://localhost:8080/covers/th01cover.jpg"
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
        }
    }.start(wait = true)
}