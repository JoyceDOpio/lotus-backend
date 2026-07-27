package server.routes

import domain.day.Day
import domain.day.IDayRepository
import domain.task.ITaskRepository
import domain.task.Task
import io.ktor.http.*
import io.ktor.serialization.*
import io.ktor.server.application.*
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid


@OptIn(ExperimentalUuidApi::class)
fun Application.taskRoutes(
    dayRepository: IDayRepository,
    taskRepository: ITaskRepository
) {
    routing {
        authenticate("auth-jwt") {
            route("/task") {
                delete() {
                    val queryParam = call.request.queryParameters["id"]
                    if (queryParam == null) {
                        call.respond(HttpStatusCode.BadRequest)
                        return@delete
                    }

                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val id = Uuid.parse(queryParam)
                            val taskToBeDeleted = taskRepository.getTask(
                                userId = Uuid.parse(userId),
                                id = id
                            )

                            if (taskToBeDeleted != null) {
                                val wasTaskSuccessfullyDeleted = taskRepository.deleteTask(
                                    userId = Uuid.parse(userId),
                                    id = id)

                                if (wasTaskSuccessfullyDeleted) call.respond(HttpStatusCode.NoContent)
                            } else {
                                call.respond(HttpStatusCode.NotFound)
                            }
                        }
                    } catch (e: Exception) {
                        println("e: $e")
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
                            val task = taskRepository.getTask(
                                userId = Uuid.parse(userId),
                                id = id
                            )
                            task?.let {
                                call.respond(task)
                            }// TODO: Handle null
                        }
                    } catch (e: Exception) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                post {
                    try {
                        println("post")
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)
                        println("userId: $userId")

                        userId?.let {
                            val task = call.receive<Task>()
                            println("task: $task")

                            task.date?.let {
                                // Check if date exists in days
                                val day = dayRepository.getDay(
                                    userId = Uuid.parse(userId),
                                    date = task.date
                                )

                                println(LocalTime(13, 30).toString())

                                if (day == null) {
                                    dayRepository.addDay(
                                        userIdValue = Uuid.parse(userId),
                                        day = Day(
                                            id = Uuid.random(),
                                            date = task.date,
                                            activeTimeStart = LocalTime.parse("06:00"),// TODO: Read the time value from settings
                                            activeTimeEnd = LocalTime.parse("21:00")// TODO: Read the time value from settings
                                        )
                                    )
                                }
                            }

                            taskRepository.addTask(
                                userIdValue = Uuid.parse(userId),
                                task = task
                            )
                            call.respond(HttpStatusCode.NoContent)
                        }
                    } catch (e: IllegalStateException) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    } catch (e: JsonConvertException) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    }
                    catch (e: Exception) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                put {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val task = call.receive<Task>()
                            println("task: $task")
                            taskRepository.editTask(
                                userId = Uuid.parse(userId),
                                task = task
                            )
                            call.respond(HttpStatusCode.NoContent)
                        }
                    } catch (e: IllegalStateException) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    } catch (e: JsonConvertException) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    } catch (e: Exception) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }
            }

            route("/tasks") {
                get() {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)
                        println("userId: $userId")

                        userId?.let {
                            val queryParam = call.request.queryParameters["day"]
                            println("day: $queryParam")

                            if (queryParam == null) {
                                call.respond(HttpStatusCode.BadRequest)
                                return@get
                            }

                            val day = LocalDate.parse(queryParam)
                            val tasks = taskRepository.getTasksPerDay(
                                userId = Uuid.parse(userId),
                                date = day
                            )
                            call.respond(tasks)
                        }
                    } catch (e: Exception) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                get("/last-priority") {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val priority = taskRepository.getLastPriority(
                                userId = Uuid.parse(userId)
                            )
                            call.respond(priority)
                        }

                    } catch (e: Exception) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }

                get("/without-date") {
                    try {
                        val principal = call.principal<JWTPrincipal>()
                        val userId = principal?.getClaim("userId", String::class)

                        userId?.let {
                            val tasks = taskRepository.getTasksWithoutDate(
                                userId = Uuid.parse(userId)
                            )
                            call.respond(tasks)
                        }
                    } catch (e: Exception) {
                        println("e: $e")
                        call.respond(HttpStatusCode.BadRequest)
                    }
                }
            }
        }
    }
}