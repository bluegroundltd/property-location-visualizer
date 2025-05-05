pluginManagement {
  resolutionStrategy {
    eachPlugin {
      val props = gradle.rootProject.properties

      when {
        requested.id.namespace?.startsWith("org.jetbrains.kotlin") == true -> {
          useVersion(props["kotlinVersion"] as String)
        }
        requested.id.id == "io.gitlab.arturbosch.detekt" -> {
          useVersion(props["detektVersion"] as String)
        }
        requested.id.id == "com.diffplug.gradle.spotless" -> {
          useVersion(props["spotlessVersion"] as String)
        }
      }
    }
  }
}

rootProject.name = "template"

include("app")
project(":app").buildFileName = "app.gradle.kts"

include("functionaltests")
project(":functionaltests").buildFileName = "functionaltests.gradle.kts"
