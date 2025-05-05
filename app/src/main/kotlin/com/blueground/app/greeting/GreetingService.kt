package com.blueground.app.greeting

import javax.inject.Singleton
import org.slf4j.LoggerFactory

@Singleton
class GreetingService {
  companion object {
    private val LOGGER = LoggerFactory.getLogger(this::class.java)
  }

  fun greeting(): Greeting {
    LOGGER.info("Greetings!")
    return Greeting(text = "Hello micronaut")
  }
}
