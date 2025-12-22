package net.coire.routing

import io.github.smiley4.ktoropenapi.post
import io.ktor.server.routing.Route

fun Route.authToken() {
    post("token", {
        description = "An endpoint to acquire a auth token"
        operationId = "postAuthToken"
        tags = setOf("Authentication")
    }) {

    }
}