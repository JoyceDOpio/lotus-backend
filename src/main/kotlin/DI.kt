import server.security.token.TokenConfig
import domain.activity.ActivityRepository
import domain.activity.IActivityRepository
import domain.day.DayRepository
import domain.day.IDayRepository
import domain.goal.GoalRepository
import domain.goal.IGoalRepository
import domain.task.ITaskRepository
import domain.task.TaskRepository
import domain.user.IUserRepository
import domain.user.UserRepository
import domain.userProfile.IUserProfileRepository
import domain.userProfile.UserProfileRepository
import com.eternalfairy.server.security.hashing.HashingService
import server.security.hashing.SHA256HashingService
import server.security.token.JwtTokenService
import server.security.token.TokenService
import io.ktor.server.application.Application
import io.ktor.server.config.getAs
import io.ktor.server.plugins.di.dependencies


fun Application.configureDependencyInjection() {
    val config = environment.config.getAs<Config>()

//    val dbUrl = config.db.url
//    val dbUser = config.db.user
//    val dbPassword = config.db.password

    val jwtAudience = config.jwt.audience
    val jwtDomain = config.jwt.domain
    val jwtIssuer = config.jwt.issuer
    val jwtRealm = config.jwt.realm
    val jwtSecret = config.jwt.secret
    // 5 days
    val expiresIn = 5L * 1000L * 60 * 60 * 24

//    val tokenService = JwtTokenService()
//    val tokenConfig = TokenConfig(
//        issuer = jwtIssuer,
//        audience = jwtAudience,
//        expiresIn = expiresIn,
//        secret = jwtSecret
//    )
    val hashingService = SHA256HashingService()

    dependencies {
        provide<IActivityRepository> {
            ActivityRepository()
        }
        provide<IDayRepository> {
            DayRepository()
        }
        provide<IGoalRepository> {
            GoalRepository()
        }
        provide< ITaskRepository> {
            TaskRepository()
        }
        provide<IUserRepository> {
            UserRepository(
                hashingService = hashingService
            )
        }
        provide<IUserProfileRepository> {
            UserProfileRepository()
        }
        provide<TokenService> {
            JwtTokenService(

            )
        }
        provide<TokenConfig> {
            TokenConfig(
                issuer = jwtIssuer,
                audience = jwtAudience,
                expiresIn = expiresIn,
                secret = jwtSecret
            )
        }
        provide<HashingService> {
            SHA256HashingService()
        }
    }
}