package com.eternalfairy.server.routes

import com.eternalfairy.domain.user.IUserRepository
import com.eternalfairy.domain.user.User
import com.eternalfairy.domain.userProfile.UserProfile
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.JsonConvertException
import io.ktor.server.application.Application
import io.ktor.server.auth.authenticate
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.put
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

//            put {
//                try {
//                    val user = call.receive<User>()
//                    repository.updateUser(user)
//                    call.respond(HttpStatusCode.NoContent)
//                } catch (ex: IllegalStateException) {
//                    call.respond(HttpStatusCode.BadRequest)
//                } catch (ex: JsonConvertException) {
//                    call.respond(HttpStatusCode.BadRequest)
//                }
//            }
        }
    }
}