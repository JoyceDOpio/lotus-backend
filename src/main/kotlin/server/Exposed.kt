package com.eternalfairy.server

import io.ktor.server.application.*
import io.ktor.server.config.getAs
import org.jetbrains.exposed.v1.jdbc.Database

suspend fun Application.configureExposed(
    databaseUrl: String,
    databaseUser: String,
    databasePassword: String
) {
    Database.connect(
        url = "jdbc:postgresql://localhost:5432/ktor_db",// TODO: Move values to an .env file
        user = "postgres",
        password = "password"
    )
}
