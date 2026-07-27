import io.ktor.server.netty.EngineMain
import kotlinx.serialization.Serializable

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
    val db: DB,
    val jwt: JWT
)

fun main(args: Array<String>) {
    EngineMain.main(args)
}
