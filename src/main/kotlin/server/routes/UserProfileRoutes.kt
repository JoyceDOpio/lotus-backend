package server.routes

import domain.userProfile.IUserProfileRepository
import domain.userProfile.UserProfile
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.JsonConvertException
import io.ktor.server.application.Application
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.put
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Application.userProfileRoutes(
    repository: IUserProfileRepository
) {
    routing {
        authenticate("auth-jwt") {
            route("/user-profile") {
                get() {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val userProfile = repository.getUserProfile(Uuid.parse(userId))
                            userProfile?.let {
                                call.respond(userProfile)
                            }// TODO: Handle null
                        }
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                put {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val userProfile = call.receive<UserProfile>()
                            repository.editUserProfile(
                                id = Uuid.parse(userId),
                                userProfile = userProfile
                            )
                            call.respond(HttpStatusCode.NoContent)
                        }
                    } catch (e: IllegalStateException) {
                        call.respond(HttpStatusCode.BadRequest)
                    } catch (e: JsonConvertException) {
                        call.respond(HttpStatusCode.BadRequest)
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }
            }
        }
    }
}