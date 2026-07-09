package com.eternalfairy.server.routes

import com.eternalfairy.domain.task.ITaskRepository
import com.eternalfairy.domain.task.Task
import io.ktor.http.*
import io.ktor.serialization.*
import io.ktor.server.application.*
import io.ktor.server.auth.authenticate
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid


@OptIn(ExperimentalUuidApi::class)
//suspend fun Application.taskRoutes() {
fun Application.taskRoutes(
    repository: ITaskRepository
) {
//    val taskRepository = dependencies.resolve<TaskRepository>()
//    val userProfileRepository = dependencies.resolve<UserProfileRepository>()

//    install(ContentNegotiation) {
//        json()
//    }

    routing {
        authenticate("/task") {
            delete("/{id}") {
                val param = call.parameters["id"]
                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@delete
                }

                val id = Uuid.parse(param)
                if (repository.deleteTask(id)) {
                    call.respond(HttpStatusCode.NoContent)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }

            get("/{day}") {
                val param = call.parameters["day"]

                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@get
                }

                val day = LocalDate.parse(param)
                val tasks = repository.getTasksPerDay(day)
                call.respond(tasks)
            }

            get("/{id}") {
                val param = call.parameters["id"]

                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@get
                }

                val id = Uuid.parse(param)
                val task = repository.getTask(id)
                task?.let {
                    call.respond(task)
                }// TODO: Handle null
            }

            get("/lastPriority") {
                val priority = repository.getLastPriority()
                priority?.let {
                    call.respond(priority)
                }// TODO: Handle null
            }

            get("/withoutDate") {
                val tasks = repository.getTasksWithoutDate()
                call.respond(tasks)
            }

            post {
                try {
                    val task = call.receive<Task>()
                    repository.insertTask(task)
                    call.respond(HttpStatusCode.NoContent)
                } catch (e: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                } catch (e: JsonConvertException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }

            put {
                try {
                    val task = call.receive<Task>()
                    repository.updateTask(task)
                    call.respond(HttpStatusCode.NoContent)
                } catch (e: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                } catch (e: JsonConvertException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }
        }
    }

//    routing {
//        val config = environment.config.getAs<Config>()
//
//        val clientId = config.aws.cognitoClientAppId
//        val clientSecret = config.aws.cognitoClientAppSecret
//
//        authenticate("server/security") {
//            post("/signup") {
//                try {
//                    val user = call.receive<User>()
//                    val auth = Auth()
//                    val cognitoResponse = auth.signUp(
//                        clientIdVal = clientId,
//                        secretKey = clientSecret,
////                        userName = ,
//                        passwordVal = user.password,
//                        email = user.email
//                    )
////                    call.respond(HttpStatusCode.NoContent)
//
//                    val cognitoUserSub = cognitoResponse.userSub
//
//                    if (cognitoUserSub == null) throw CognitoException()
//
//                    // Create user profile
//                    userProfileRepository.insertUserProfile(
//                        UserProfile(
////                            firstName = ""
////                            lastName = "",
//                            name = user.name,
//                            email = user.email,
//                            cognitoSub = cognitoUserSub
//                        )
//                    )
//
//                    call.respondText("Signup successful. Please verify your email")
//                } catch (e: IllegalStateException) {
//                    call.respond(HttpStatusCode.BadRequest)
//                } catch (e: JsonConvertException) {
//                    call.respond(HttpStatusCode.BadRequest)
//                } catch (e: CognitoException) {
//                    call.respond(e.message as Any)
//                }
//            }
//        }
//
//
//    }
}