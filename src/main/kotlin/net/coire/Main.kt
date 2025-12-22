package net.coire

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.cors.routing.CORS
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlinx.serialization.json.Json
import net.coire.misc.BANNER

/**
 * args[0] = port ?: 9000
 */
fun main(args: Array<String>) {
    println(BANNER)
    embeddedServer(
        factory = CIO,
        port = args.firstOrNull()?.toIntOrNull() ?: 9000,
        module = Application::module
    ).start(wait = true)
}

fun Application.module() {
    // Serialization
    install(ContentNegotiation) {
        Json {
            ignoreUnknownKeys = true
        }
    }

    // CORS
    install(CORS) {
        anyHost()
    }

    // TODO: which auth shall we use?

    routing {
        // TODO: Create Endpoints here
        route("coire") {
            route("api") {
                route("v1") {

                }
            }
        }
    }
}