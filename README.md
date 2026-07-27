# Lotus

This project was created using the [Ktor Project Generator](https://start.ktor.io).

Here are some useful links to get you started:
 * [Ktor Documentation](https://ktor.io/docs/home.html)
 * [Ktor GitHub page](https://github.com/ktorio/ktor)
 * [Ktor Slack chat](https://app.slack.com/client/T09229ZC6/C0A974TJ9). [Request an invite](https://surveys.jetbrains.com/s3/kotlin-slack-sign-up).


## Features
Here's a list of features included in this project:

| Name | Description |
|------|-------------|
| [Resources](https://start.ktor.io/p/io.ktor/server-resources) | Provides type-safe routing |
| [Rate Limiting](https://start.ktor.io/p/io.github.flaxoos/server-rate-limiting) | Manage request rate limiting as you see fit |
| [kotlinx.serialization](https://start.ktor.io/p/io.ktor/server-kotlinx-serialization) | Handles JSON serialization using kotlinx.serialization library |
| [Content Negotiation](https://start.ktor.io/p/io.ktor/server-content-negotiation) | Provides automatic content conversion according to Content-Type and Accept headers |
| [PostgreSQL](https://start.ktor.io/p/org.jetbrains/server-postgres) | Adds Postgres database support |
| [Exposed](https://start.ktor.io/p/org.jetbrains/server-exposed) | Adds Exposed database to your application |
| [Request Validation](https://start.ktor.io/p/io.ktor/server-request-validation) | Adds validation for incoming requests |
| [Sessions](https://start.ktor.io/p/io.ktor/server-sessions) | Adds support for persistent sessions through cookies or headers |
| [CSRF](https://start.ktor.io/p/io.ktor/server-csrf) | Cross-site request forgery mitigation |
| [Authentication](https://start.ktor.io/p/io.ktor/server-security) | Provides extension point for handling the Authorization header |
| [Authentication OAuth](https://start.ktor.io/p/io.ktor/server-security-oauth) | Handles OAuth Bearer authentication scheme |
| [Authentication JWT](https://start.ktor.io/p/io.ktor/server-security-jwt) | Handles JSON Web Token (JWT) bearer authentication scheme |
| [Authentication Basic](https://start.ktor.io/p/io.ktor/server-security-basic) | Handles 'Basic' username / password authentication scheme |
| [HttpsRedirect](https://start.ktor.io/p/io.ktor/server-https-redirect) | Redirects insecure HTTP requests to the respective HTTPS endpoint |


## Building & Running
To build or run the project, run:


```
docker compose up
```


If the server starts successfully, you'll see the following output:
```
2024-12-04 14:32:45.584 [main] INFO  Application - Application started in 0.303 seconds.
2024-12-04 14:32:45.682 [main] INFO  Application - Responding at http://0.0.0.0:8080
```

## .env file
```
COGNITO_CLIENT_APP_ID=
COGNITO_CLIENT_APP_SECRET=

DATABASE_URL=
DATABASE_USER=
DATABASE_PASSWORD=

KTOR_PORT=

POSTGRES_DB=
POSTGRES_USER=
POSTGRES_PASSWORD=
POSTGRES_PORT=

PGADMIN_DEFAULT_EMAIL=
PGADMIN_DEFAULT_PASSWORD=
```

# Heroku
### Procfile file
Needed for Heroku deployment

Create a file called Procfile without any extensions. Inside it type:

```
web: ./build/install/ktor-get-started-sample/bin/ktor-get-started-sample
```

You might need to replace ```ktor-get-started-sample``` with your project name.

https://ktor.io/docs/heroku.html#java-version

### Java version
By default, Heroku uses Java 25 to run your application. If your Ktor application is compiled with a different Java version, you need to specify it explicitly to avoid deployment failures.

To specify the Java version, create a system.properties file in your project's root folder with the following content:

```
java.runtime.version=21
```
