package com.blueground.app.greeting

import io.micronaut.scheduling.annotation.Scheduled
import javax.inject.Singleton

@Singleton
class GreetingJob(
  private val greetingService: GreetingService
) {

  @Scheduled(fixedDelay = "60s", initialDelay = "5s")
  fun execute() {
    greetingService.greeting()
  }
}
