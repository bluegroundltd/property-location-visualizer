import com.diffplug.gradle.spotless.SpotlessExtension

val detektVersion: String by project
val jaegerThriftVersion: String by project
val kotlinVersion: String by project
val logbackVersion: String by project
val micronautBOMVersion: String by project
val micronautDataBOMVersion: String by project
val micronautJDBCHikariVersion: String by project
val micronautOpenAPIVersion: String by project
val micronautRabbitMQVersion: String by project
val postgreSQLJDBCVersion: String by project
val spockVersion: String by project
val swaggerAnnotationsVersion: String by project

plugins {
  groovy
  codenarc
  kotlin("jvm")
  kotlin("kapt")
  id("io.gitlab.arturbosch.detekt")
  id("com.diffplug.gradle.spotless")
}

java {
  sourceCompatibility = JavaVersion.VERSION_11
  targetCompatibility = JavaVersion.VERSION_11
}

allprojects {
  repositories {
    mavenCentral()
    jcenter()
  }
}

subprojects {
  apply(plugin = "groovy")
  apply(plugin = "codenarc")
}

configure(subprojects - project(":functionaltests")) {
  apply(plugin = "org.jetbrains.kotlin.jvm")
  apply(plugin = "kotlin-kapt")
  apply(plugin = "io.gitlab.arturbosch.detekt")
  apply(plugin = "com.diffplug.gradle.spotless")

  dependencies {
    implementation("org.postgresql:postgresql:$postgreSQLJDBCVersion")
    implementation("io.jaegertracing:jaeger-thrift:$jaegerThriftVersion")
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:$kotlinVersion")
    implementation("org.jetbrains.kotlin:kotlin-reflect:$kotlinVersion")

    // Micronaut Main Deps
    implementation(platform("io.micronaut:micronaut-bom:$micronautBOMVersion"))
    implementation("io.micronaut:micronaut-tracing")
    implementation("io.micronaut:micronaut-http-server-netty")
    implementation("io.micronaut:micronaut-management")
    implementation("io.micronaut:micronaut-runtime")
    implementation("io.micronaut.security:micronaut-security")
    kapt(platform("io.micronaut:micronaut-bom:$micronautBOMVersion"))
    kapt("io.micronaut:micronaut-inject-java")
    kapt("io.micronaut.security:micronaut-security-annotations")

    // Micronaut Data Deps
    implementation(platform("io.micronaut.data:micronaut-data-bom:$micronautDataBOMVersion"))
    implementation("io.micronaut.data:micronaut-data-hibernate-jpa")
    kapt(platform("io.micronaut.data:micronaut-data-bom:$micronautDataBOMVersion"))
    kapt("io.micronaut.data:micronaut-data-processor")

    // Micronaut Configuration Deps
    implementation("io.micronaut.configuration:micronaut-rabbitmq:$micronautRabbitMQVersion")
    implementation("io.micronaut.configuration:micronaut-jdbc-hikari:$micronautJDBCHikariVersion")
    kapt("io.micronaut.configuration:micronaut-openapi:$micronautOpenAPIVersion")

    implementation("io.swagger.core.v3:swagger-annotations:$swaggerAnnotationsVersion")
    runtimeOnly("ch.qos.logback:logback-classic:$logbackVersion")

    testImplementation("org.spockframework:spock-core:$spockVersion")
  }

  val subprojectJvmTarget = JavaVersion.VERSION_11.toString()

  tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    dependsOn("spotlessKotlinApply")

    sourceCompatibility = subprojectJvmTarget
    targetCompatibility = subprojectJvmTarget

    kotlinOptions {
      jvmTarget = subprojectJvmTarget
      freeCompilerArgs = listOf("-Xjsr305=strict")
    }
  }

  kapt {
    arguments {
      arg("micronaut.processing.incremental", true)
    }
  }

  detekt {
    failFast = true
    parallel = true
    buildUponDefaultConfig = true
    input = files("$projectDir/src/main/kotlin")
    config = files(rootProject.file("config/detekt/detekt.yml")) // custom config rules overwriting default ones
    baseline = file(rootProject.file("config/detekt/baseline.xml")) // suppress issues before introducing detekt
    reports {
      xml.enabled = false
      txt.enabled = false
      html.destination = file("$buildDir/reports/detekt/detekt.html")
    }
  }

  tasks.withType<io.gitlab.arturbosch.detekt.Detekt> {
    jvmTarget = subprojectJvmTarget
  }

  configure<SpotlessExtension> {
    kotlin {
      target("src/**/*.kt")
      ktlint()
      trimTrailingWhitespace()
      endWithNewline()
    }

    kotlinGradle {
      ktlint()
      trimTrailingWhitespace()
      endWithNewline()
    }
  }
}

// registers a new task in the root project the executes the 'run' task of the application project 'app'
tasks.register("run") {
  dependsOn(project(":app").tasks.getByName("run"))
}

gradle.buildFinished {
  // delete root build directory which is created by default in multi-module projects
  delete(rootProject.buildDir)
}
