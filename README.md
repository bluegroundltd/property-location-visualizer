# Micronaut Template

## Java Version

Micronaut Template project makes use of Java 11 version.

## How to use

In order to use this Micronaut Template project, press the
`Use this template` button on the top right of the repository's main page.

![Use this template](./images/use_this_template.png)

## Static analysis & formatting

* Static analysis is provided by _Detekt_

```shell
./gradlew detekt
```

* Formatting is provided by _Spotless_

```shell
./gradlew spotlessApply
```

## Running functional tests

```shell
cp .env.sample .env.local
./gradlew functionalTest
```

## Migrations

Migration files located in `app/src/main/resources/databasemigrations` and are managed by `Flyway`.

### Run the generateMigration Gradle task to generate a new SQL migration file

```shell
./gradlew generateMigration -PflywayScriptName=<SQL_SCRIPT_DESCRIPTION>V<TIMESTAMP>**<SQL_SCRIPT_DESCRIPTION>.sql
```

## Using Micronaut Template Gradle plugin

Add the following in any of your subprojects:

```kotlin
plugins { 
    id("com.blueground.micronaut.template")
}
```

then you can use any of the available extensions.

## Using HealthCheck extension

After adding the Micronaut Template plugin above:

```kotlin
healthCheckExtension {
    healthEndpoint.set("http://localhost:8080/management/health")
}
```

## API docs

Open [Swagger](localhost:8080/swagger-ui)

## Dependencies versioning

All dependency versioning is managed through `gradle.properties` in the root of project.

## Kotlin code style

Template project's Kotlin code style is the official one. If you need to make any changes you can update `.editorconfig`
.
