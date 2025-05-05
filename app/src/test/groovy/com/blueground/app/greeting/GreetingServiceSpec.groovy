package com.blueground.app.greeting

import spock.lang.Specification

class GreetingServiceSpec extends Specification {
  GreetingService greetingService

  def setup() {
    greetingService = new GreetingService()
  }

  def "Get greeting"() {
    when:
    Greeting response = greetingService.greeting()

    then:
    0 * _

    and:
    response.text == "Hello micronaut"
  }
}
