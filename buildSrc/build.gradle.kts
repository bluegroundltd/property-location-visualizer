plugins {
  `kotlin-dsl`
}

repositories {
  mavenCentral()
  jcenter()
}

group = "com.blueground.micronaut.template"
version = "0.0.1"

/**
 * Register [BGMicronautPlugin], in order to be discoverable from
 * any other project of `template`, by its ID.
 * */
gradlePlugin {
  plugins {
    create("bgMicronautPlugin") {
      id = "com.blueground.micronaut.template"
      displayName = "Collection of Blueground's Micronaut template plugins"
      implementationClass = "com.blueground.micronaut.MicronautTemplatePlugin"
    }
  }
}


dependencies {
  implementation(gradleApi())
  implementation("khttp:khttp:1.0.0") {
    because("Used in order to `ping` the Docker app launched for functional tests.")
  }
}
