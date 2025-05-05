val appVersion: String by project

plugins {
  application
  id("com.github.johnrengelman.shadow") version "6.1.0"
}

description = "Template Application"
group = "com.blueground"
version = appVersion

application {
  // Desired way mainClass.set("<main class>") causes an issue during jar packaging
  // https://github.com/johnrengelman/shadow/issues/336
  @Suppress("DEPRECATION")
  mainClassName = "com.blueground.app.App"
}

tasks.named<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar>("shadowJar") {
  mergeServiceFiles()
  manifest {
    attributes["Main-Class"] = "com.blueground.app.App"
  }
}

tasks.build.get().dependsOn(tasks.named("shadowJar"))

tasks.register<Exec>("dockerBuild") {
  dependsOn(tasks.build)
  description = "Builds a docker image"
  group = ApplicationPlugin.APPLICATION_GROUP
  commandLine = listOf("docker-compose", "build", "template")
}

tasks.register<Exec>("dockerStart") {
  dependsOn("dockerBuild")
  description = "Runs a docker container."
  group = ApplicationPlugin.APPLICATION_GROUP
  commandLine = if (project.gradle.startParameter.taskNames.contains("dockerStart")) {
    listOf("docker-compose", "up")
  } else {
    listOf("docker-compose", "up", "-d")
  }
}

tasks.register<Exec>("dockerStop") {
  description = "Stops and removes a docker container."
  group = ApplicationPlugin.APPLICATION_GROUP
  commandLine = listOf("docker-compose", "down")
}
