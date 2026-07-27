package server

import Config
import io.ktor.server.application.Application
import io.ktor.server.config.getAs
import org.jetbrains.exposed.v1.jdbc.Database

fun Application.configureExposed() {
    val config = environment.config.getAs<Config>()

    val databaseUrl = config.db.url
    val databaseUser = config.db.user
    val databasePassword = config.db.password

    Database.connect(
        url = databaseUrl,
        driver = "org.postgresql.Driver",
        user = databaseUser,
        password = databasePassword
    )
}
