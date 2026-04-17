package pl.karmekk.server

import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import org.jetbrains.exposed.v1.jdbc.Database

fun main() {
    Database.connect("jdbc:h2:mem:test", driver = "org.h2.Driver")

    embeddedServer(Netty, port = 8080) {
        install(ContentNegotiation) {
            json()
        }
        routing {
            get("/") {
                call.respondText("幻想郷へようこそ")
            }

            get("/hello/{name}") {
                val name = call.parameters["name"] ?: "unknown"

                call.respond(mapOf("message" to "Hello, $name"))
            }
        }
    }.start(wait = true)
}