package com.eternalfairy.server.routes

import com.eternalfairy.domain.goal.Goal
import com.eternalfairy.domain.goal.IGoalRepository
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.JsonConvertException
import io.ktor.server.application.Application
import io.ktor.server.auth.authenticate
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.routing
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Application.goalRoutes(
    repository: IGoalRepository
) {
    routing {
        authenticate("/goal") {
            delete("/{id}") {
                val param = call.parameters["id"]
                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@delete
                }

                val id = Uuid.parse(param)
                if (repository.deleteGoal(id)) {
                    call.respond(HttpStatusCode.NoContent)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }

            get("/{id}") {
                val param = call.parameters["id"]

                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@get
                }

                val id = Uuid.parse(param)
                val goal = repository.getGoal(id)
                goal?.let {
                    call.respond(goal)
                }// TODO: Handle null
            }

            get("/lastPriority") {
                val priority = repository.getLastPriority()
                priority?.let {
                    call.respond(priority)
                }// TODO: Handle null
            }

            post {
                try {
                    val goal = call.receive<Goal>()
                    repository.insertGoal(goal)
                    call.respond(HttpStatusCode.NoContent)
                } catch (e: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                } catch (e: JsonConvertException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }

            put {
                try {
                    val goal = call.receive<Goal>()
                    repository.updateGoal(goal)
                    call.respond(HttpStatusCode.NoContent)
                } catch (e: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                } catch (e: JsonConvertException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }
        }
    }
}