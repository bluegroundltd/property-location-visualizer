package com.blueground.app.greeting

import spock.lang.Specification

class GreetingControllerSpec extends Specification {
  GreetingService greetingService
  GreetingController greetingController

  def setup() {
    greetingService = new GreetingService()
    greetingController = new GreetingController(greetingService)
  }

  def "Get greeting"() {
    when:
    Greeting response = greetingController.get()

    then:
    0 * _

    and:
    response.text == "Hello micronaut"
  }
}
