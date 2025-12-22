package net.coire

import io.github.smiley4.ktoropenapi.OpenApi
import io.github.smiley4.ktoropenapi.openApi
import io.github.smiley4.ktorswaggerui.swaggerUI
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.authenticate
import io.ktor.server.cio.CIO
import io.ktor.server.engine.embeddedServer
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.cors.routing.CORS
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlinx.serialization.json.Json
import net.coire.misc.BANNER
import net.coire.routing.authSession
import net.coire.routing.authToken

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

    // OpenApi Specification
    install(OpenApi) {
        info {
            title = "coire backend api"
            description = "This is the documentation for the coire backend api"
        }
    }

    // TODO: which auth shall we use?

    routing {
        route("coire") {
            route("api") {
                route("v1") {
                    route("docs") {
                        route("api.json") {
                            // for providing the api spec on runtime
                            openApi()
                        }
                        route("api") {
                            // for providing the api documentation UI
                            swaggerUI("/coire/api/v1/docs/api.json")
                        }
                    }
                    route("auth") {
                        authSession()
                        authToken()
                    }
                }
            }
        }
    }
}