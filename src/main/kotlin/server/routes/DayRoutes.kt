package com.eternalfairy.server.routes

import com.eternalfairy.domain.day.Day
import com.eternalfairy.domain.day.IDayRepository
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
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
fun Application.dayRoutes(
    repository: IDayRepository
) {
    routing {
        authenticate("/day") {
            delete("/{id}") {
                val param = call.parameters["id"]
                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@delete
                }

                val id = Uuid.parse(param)
                if (repository.deleteDay(id)) {
                    call.respond(HttpStatusCode.NoContent)
                } else {
                    call.respond(HttpStatusCode.NotFound)
                }
            }

            get("/{date}") {
                val param = call.parameters["date"]

                if (param == null) {
                    call.respond(HttpStatusCode.BadRequest)
                    return@get
                }

                val date = LocalDate.parse(param)
                val day = repository.getDay(date)
                day?.let {
                    call.respond(day)
                }// TODO: Handle null
            }

            post {
                try {
                    val day = call.receive<Day>()
                    repository.insertDay(day)
                    call.respond(HttpStatusCode.NoContent)
                } catch (e: IllegalStateException) {
                    call.respond(HttpStatusCode.BadRequest)
                } catch (e: JsonConvertException) {
                    call.respond(HttpStatusCode.BadRequest)
                }
            }

            put {
                try {
                    val day = call.receive<Day>()
                    repository.updateDay(day)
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