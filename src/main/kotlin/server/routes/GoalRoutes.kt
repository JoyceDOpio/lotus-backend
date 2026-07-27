package server.routes

import domain.goal.Goal
import domain.goal.IGoalRepository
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
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Application.goalRoutes(
    repository: IGoalRepository
) {
    routing {
        authenticate("auth-jwt") {
            route("/goal") {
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

                            val goalToBeDeleted = repository.getGoal(
                                userId = Uuid.parse(userId),
                                id = id
                            )

                            if (goalToBeDeleted != null) {
                                val wasGoalSuccessfullyDeleted = repository.deleteGoal(
                                    userId = Uuid.parse(userId),
                                    id = id)

                                if (wasGoalSuccessfullyDeleted) call.respond(HttpStatusCode.NoContent)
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
                            val queryParam = call.request.queryParameters["id"]

                            if (queryParam == null) {
                                call.respond(HttpStatusCode.BadRequest)
                                return@get
                            }

                            val id = Uuid.parse(queryParam)
                            val goal = repository.getGoal(
                                userId = Uuid.parse(userId),
                                id = id
                            )
                            goal?.let {
                                call.respond(goal)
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
                            val goal = call.receive<Goal>()
                            repository.addGoal(
                                userIdValue = Uuid.parse(userId),
                                goal = goal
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
                            val goal = call.receive<Goal>()
                            repository.editGoal(
                                userId = Uuid.parse(userId),
                                goal = goal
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

            route("/goals") {
                get() {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val goals = repository.getGoals(Uuid.parse(userId))
                            call.respond(goals)
                        }
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                get("/last-priority") {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val priority = repository.getLastPriority(Uuid.parse(userId))
                            call.respond(priority)
                        }
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }
            }
        }
    }
}