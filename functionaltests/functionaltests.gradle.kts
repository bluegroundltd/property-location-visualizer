val spockVersion: String by project
val groovyHttpBuilderVersion: String by project

description = "Functional tests"

plugins {
  id("com.blueground.micronaut.template")
}

buildscript {
  repositories {
    mavenCentral()
  }
}

dependencies {
  implementation("org.spockframework:spock-core:$spockVersion")
  implementation("org.codehaus.groovy.modules.http-builder:http-builder:$groovyHttpBuilderVersion")
}

tasks.test {
  enabled = false
}

tasks.register<Test>("functionalTest") {
  dependsOn("healthCheck")
  finalizedBy(project(":app").tasks.named("dockerStop"))
  shouldRunAfter(project(":app").tasks.test)
  description = "Runs the functional tests."
  group = LifecycleBasePlugin.VERIFICATION_GROUP
}

tasks.named("healthCheck") {
  dependsOn(project(":app").tasks.named("dockerStart"))
  description = "Checks health status of the service."
  group = LifecycleBasePlugin.VERIFICATION_GROUP
}

healthCheckExtension {
  healthEndpoint.set("http://localhost:8080/management/health")
}
