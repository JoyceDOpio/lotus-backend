package server.routes

import domain.day.Day
import domain.day.IDayRepository
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.JsonConvertException
import io.ktor.server.application.Application
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Application.dayRoutes(
    repository: IDayRepository
) {
    routing {
        authenticate("auth-jwt") {
            route("/day") {
                delete() {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val queryParam = call.request.queryParameters["id"]

                            if (queryParam == null) {
                                call.respond(HttpStatusCode.BadRequest)
                                return@delete
                            }

                            val id = Uuid.parse(queryParam)
                            if (repository.deleteDay(
                                    userId = Uuid.parse(userId),
                                    id = id
                            )) {
                                call.respond(HttpStatusCode.NoContent)
                            } else {
                                call.respond(HttpStatusCode.NotFound)
                            }
                        }
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                get() {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val queryParam = call.request.queryParameters["date"]

                            if (queryParam == null) {
                                call.respond(HttpStatusCode.BadRequest)
                                return@get
                            }

                            val date = LocalDate.parse(queryParam)
                            val day = repository.getDay(
                                userId = Uuid.parse(userId),
                                date = date
                            )
                            day?.let {
                                call.respond(day)
                            }// TODO: Handle null
                        }
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                post {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val day = call.receive<Day>()
                            repository.addDay(
                                userIdValue = Uuid.parse(userId),
                                day = day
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

                put {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val day = call.receive<Day>()
                            repository.editDay(
                                userId = Uuid.parse(userId),
                                day = day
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