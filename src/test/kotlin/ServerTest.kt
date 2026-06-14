package com.eternalfairy

import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import kotlin.test.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.server.plugins.di.dependencies
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.testing.*
import kotlin.test.*

//suspend function Application.configureTestApp() {
//    dependencies {
//        provide<TaskRepository> {
//            FakeTaskRepository()
//        }
//    }
//    configureSerialization()
//    configureStatusPages()
//    configureRouting()
//}

//class ServerTest {

//    @Test
//    fun `test root endpoint`() = testApplication {
//        // loads default configuration
//        configure()
//        // verify server root returns 200
//        assertEquals(HttpStatusCode.OK, client.get("/").status)
//    }

//    @Test
//    fun tasksCanBeFoundByPriority() = testApplication {
//        application {
//            configureTestApp()
//        }
//
//        val client = createClient {
//            install(ContentNegotiation) {
//                json()
//            }
//        }
//
//        val response = client.get("/tasks/byPriority/Medium")
//        val results = response.body<List<Task>>()
//
//        assertEquals(HttpStatusCode.OK, response.status)
//
//        val expectedTaskNames = listOf("gardening", "painting")
//        val actualTaskNames = results.map(Task::name)
//        assertContentEquals(expectedTaskNames, actualTaskNames)
//    }
//
//    @Test
//    fun invalidPriorityProduces400() = testApplication {
//        application {
//            configureTestApp()
//        }
//        val response = client.get("/tasks/byPriority/Invalid")
//        assertEquals(HttpStatusCode.BadRequest, response.status)
//    }
//
//    @Test
//    fun unusedPriorityProduces404() = testApplication {
//        application {
//            configureTestApp()
//        }
//
//        val response = client.get("/tasks/byPriority/Vital")
//        assertEquals(HttpStatusCode.NotFound, response.status)
//    }
//
//    @Test
//    fun newTasksCanBeAdded() = testApplication {
//        application {
//            configureTestApp()
//        }
//
//        val client = createClient {
//            install(ContentNegotiation) {
//                json()
//            }
//        }
//
//        val task = Task("swimming", "Go to the beach", Priority.Low)
//        val response1 = client.post("/tasks") {
//            header(
//                HttpHeaders.ContentType,
//                ContentType.Application.Json
//            )
//
//            setBody(task)
//        }
//        assertEquals(HttpStatusCode.NoContent, response1.status)
//
//        val response2 = client.get("/tasks")
//        assertEquals(HttpStatusCode.OK, response2.status)
//
//        val taskNames = response2
//            .body<List<Task>>()
//            .map { it.name }
//
//        assertContains(taskNames, "swimming")
//    }
//}
