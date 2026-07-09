package com.eternalfairy

import com.eternalfairy.auth.token.TokenConfig
import com.eternalfairy.domain.task.TaskRepository
import com.eternalfairy.domain.user.UserRepository
import com.eternalfairy.domain.userProfile.UserProfileRepository
import com.eternalfairy.server.routes.authenticate
import com.eternalfairy.server.configureExposed
import com.eternalfairy.server.security.configureSecurity
import com.eternalfairy.server.routes.getSecretInfo
import com.eternalfairy.server.security.hashing.SHA256HashingService
import com.eternalfairy.server.security.token.JwtTokenService
import com.eternalfairy.server.routes.signIn
import com.eternalfairy.server.routes.signUp
import com.eternalfairy.server.routes.taskRoutes
import com.eternalfairy.server.routes.userProfileRoutes
import com.eternalfairy.server.routes.userRoutes
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.*
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.bearer
import io.ktor.server.config.getAs
import io.ktor.server.netty.EngineMain
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.routing.routing
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.Serializable

@Serializable
data class AWS(
    val cognitoClientAppId: String,
    val cognitoClientAppSecret: String
)

@Serializable
data class DB(
    val url: String,
    val user: String,
    val password: String
)

@Serializable
data class JWT(
    val audience: String,
    val domain: String,
    val issuer: String,
    val realm: String,
    val secret: String
)
@Serializable
data class Config(
    val aws: AWS,
    val db: DB,
    val jwt: JWT
)

class CognitoException: Exception("Cognito user subscription cannot be null")

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    install(ContentNegotiation) {
        json()
    }
    install(Authentication) {
        bearer {
            // Configure bearer authentication
        }
    }

    val config = environment.config.getAs<Config>()

    val dbUrl = config.db.url
    val dbUser = config.db.user
    val dbPassword = config.db.password

    runBlocking {
        configureExposed(
            databaseUrl = dbUrl,
            databaseUser = dbUser,
            databasePassword = dbPassword,
        )
    }

    val jwtAudience = config.jwt.audience
    val jwtDomain = config.jwt.domain
    val jwtIssuer = config.jwt.issuer
    val jwtRealm = config.jwt.realm
    val jwtSecret = config.jwt.secret

    val tokenService = JwtTokenService()
    val tokenConfig = TokenConfig(
        issuer = jwtIssuer,
        audience = jwtAudience,
        expiresIn = 5L * 1000L * 60 * 60 * 24,
        secret = jwtSecret
    )
    val hashingService = SHA256HashingService()

//    configureDependencies()
    configureSecurity(
        jwtAudience = jwtAudience,
        jwtDomain = jwtDomain,
        jwtRealm = jwtRealm,
        jwtSecret = jwtSecret,
        config = tokenConfig
    )


    val taskRepository = TaskRepository()
    val userRepository = UserRepository()
    val userProfileRepository = UserProfileRepository()

    routing {
        authenticate()
        getSecretInfo()
        signIn(
            hashingService = hashingService,
            userRepository = userRepository,
            tokenConfig = tokenConfig,
            tokenService = tokenService
        )
        signUp(
            hashingService = hashingService,
            userRepository = userRepository,
            userProfileRepository = userProfileRepository
        )
        taskRoutes(taskRepository)
        userRoutes(userRepository)
        userProfileRoutes(userProfileRepository)
    }
}

//fun Application.configureDependencies() {
//    dependencies {
//        provide<IActivityRepository> {
//            ActivityRepository()
//        }
//        provide<IDayRepository> {
//            DayRepository()
//        }
//        provide<IGoalRepository> {
//            GoalRepository()
//        }
//        provide<ITaskRepository> {
//            TaskRepository()
//        }
//        provide<IUserProfileRepository> {
//            UserProfileRepository()
//        }
//        provide<IVoiceNoteRepository> {
//            VoiceNoteRepository()
//        }
//    }
//}
