package server.routes

import domain.activity.Activity
import domain.activity.IActivityRepository
import domain.day.Day
import domain.day.IDayRepository
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.JsonConvertException
import io.ktor.server.application.Application
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Application.activityRoutes(
    dayRepository: IDayRepository,
    activityRepository: IActivityRepository
) {
//    val activityRepository = dependencies.resolve<IActivityRepository>()

    routing {
        authenticate("auth-jwt") {
            route("/activity") {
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
                            val activityToBeDeleted = activityRepository.getActivity(
                                userId = Uuid.parse(userId),
                                id = id
                            )
                            if (activityToBeDeleted != null) {
                                val wasActivitySuccessfullyDeleted = activityRepository.deleteActivity(
                                    userId = Uuid.parse(userId),
                                    id = id)
                                if (wasActivitySuccessfullyDeleted) call.respond(HttpStatusCode.NoContent)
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
                            val activity = activityRepository.getActivity(
                                userId = Uuid.parse(userId),
                                id = id
                            )
                            activity?.let {
                                call.respond(activity)
                            }// TODO: Handle null
                        }
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                get("/main") {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val activity = activityRepository.getRecordedActivityMain(
                                userId = Uuid.parse(userId)
                            )
                            activity?.let {
                                call.respond(activity)
                            }// TODO: Handle null
                        }
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                get("/sub") {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val activity = activityRepository.getRecordedActivitySub(
                                userId = Uuid.parse(userId)
                            )
                            activity?.let {
                                call.respond(activity)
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
                            val activity = call.receive<Activity>()

                            activity.date.let {
                                // Check if date exists in days
                                val day = dayRepository.getDay(
                                    userId = Uuid.parse(userId),
                                    date = activity.date
                                )

                                if (day == null) {
                                    dayRepository.addDay(
                                        userIdValue = Uuid.parse(userId),
                                        day = Day(
                                            id = Uuid.random(),
                                            date = activity.date,
                                            activeTimeStart = LocalTime.parse("06:00"),// TODO: Read the time value from settings
                                            activeTimeEnd = LocalTime.parse("21:00")// TODO: Read the time value from settings
                                        )
                                    )
                                }
                            }

                            activityRepository.addActivity(
                                userIdValue = Uuid.parse(userId),
                                activity = activity
                            )
                            call.respond(HttpStatusCode.NoContent)
                        }
                    } catch (e: IllegalStateException) {
                        call.respond(HttpStatusCode.BadRequest)
                    } catch (e: JsonConvertException) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                put {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val activity = call.receive<Activity>()
                            activityRepository.editActivity(
                                userId = Uuid.parse(userId),
                                activity = activity
                            )
                            call.respond(HttpStatusCode.NoContent)
                        }
                    } catch (e: IllegalStateException) {
                        call.respond(HttpStatusCode.BadRequest)
                    } catch (e: JsonConvertException) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }
            }

            route("/activities") {
                get() {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val queryParam = call.request.queryParameters["day"]

                            if (queryParam == null) {
                                call.respond(HttpStatusCode.BadRequest)
                                return@get
                            }

                            val day = LocalDate.parse(queryParam)
                            val activities = activityRepository.getActivitiesPerDay(
                                userId = Uuid.parse(userId),
                                date = day
                            )
                            call.respond(activities)
                        }
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }
            }
        }
    }
}