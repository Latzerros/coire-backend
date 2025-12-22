package net.coire.routing

import io.github.smiley4.ktoropenapi.post
import io.ktor.server.routing.Route

fun Route.authSession() {
    post("session", {
        description = "An endpoint for retrieving a server session authentication"
        operationId = "postAuthSession"
        tags = setOf("Authentication")
    }) {

    }
}