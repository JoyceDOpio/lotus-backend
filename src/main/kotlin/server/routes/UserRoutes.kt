package com.eternalfairy.server.routes

import com.eternalfairy.domain.user.IUserRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.auth.authenticate
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.routing
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Application.userRoutes(
    repository: IUserRepository
) {
    routing {
        authenticate("/user") {
            delete("/{id}") {
                val param = call.parameters["id"]
                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@delete
                }

                val id = Uuid.parse(param)
                if (repository.deleteUser(id)) {
                    call.respond(HttpStatusCode.NoContent)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }

            // TODO: Add update route

        }
    }
}