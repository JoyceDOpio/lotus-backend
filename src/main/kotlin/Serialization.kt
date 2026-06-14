package com.eternalfairy

import com.eternalfairy.model.data.Task
import com.eternalfairy.model.repository.TaskRepository
import io.ktor.http.*
import io.ktor.serialization.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
suspend fun Application.configureSerialization() {
    val taskRepository = dependencies.resolve<TaskRepository>()

    install(ContentNegotiation) {
        json()
    }
    routing {
        route("/tasks") {
            get("/{day}") {
                val param = call.parameters["day"]

                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@get
                }

                val day = LocalDate.parse(param)
                val tasks = taskRepository.getTasksPerDay(day)
                call.respond(tasks)
            }

            get("/{id}") {
                val param = call.parameters["id"]

                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@get
                }

                val id = Uuid.parse(param)
                val task = taskRepository.getTask(id)
                task?.let {
                    call.respond(task)
                }// TODO: Handle null
            }

            get("/withoutDate") {
                val tasks = taskRepository.getTasksWithoutDate()
                call.respond(tasks)
            }

            get("/lastPriority") {
                val priority = taskRepository.getLastPriority()
                priority?.let {
                    call.respond(priority)
                }// TODO: Handle null
            }

            post {
                try {
                    val task = call.receive<Task>()
                    taskRepository.insertTask(task)
                    call.respond(HttpStatusCode.NoContent)
                } catch (ex: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                } catch (ex: JsonConvertException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }

            delete("/{id}") {
                val param = call.parameters["id"]
                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@delete
                }

                val id = Uuid.parse(param)
                if (taskRepository.deleteTask(id)) {
                    call.respond(HttpStatusCode.NoContent)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }
        }
    }
}