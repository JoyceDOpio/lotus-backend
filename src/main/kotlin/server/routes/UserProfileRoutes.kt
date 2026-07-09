package com.eternalfairy.server.routes

import com.eternalfairy.domain.userProfile.IUserProfileRepository
import com.eternalfairy.domain.userProfile.UserProfile
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.JsonConvertException
import io.ktor.server.application.Application
import io.ktor.server.auth.authenticate
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.routing
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Application.userProfileRoutes(
    repository: IUserProfileRepository
) {
    routing {
        authenticate("/user-profile") {
            get("/{id}") {
                val param = call.parameters["id"]

                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@get
                }

                val id = Uuid.parse(param)
                val userProfile = repository.getUserProfile(id)
                userProfile?.let {
                    call.respond(userProfile)
                }// TODO: Handle null
            }

            post {
                try {
                    val userProfile = call.receive<UserProfile>()
                    repository.insertUserProfile(userProfile)
                    call.respond(HttpStatusCode.NoContent)
                } catch (ex: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                } catch (ex: JsonConvertException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }

            put {
                try {
                    val userProfile = call.receive<UserProfile>()
                    repository.updateUserProfile(userProfile)
                    call.respond(HttpStatusCode.NoContent)
                } catch (ex: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                } catch (ex: JsonConvertException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }
        }
    }
}