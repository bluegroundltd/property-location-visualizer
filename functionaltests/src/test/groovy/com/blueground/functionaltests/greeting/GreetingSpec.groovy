package com.blueground.functionaltests.greeting

import com.blueground.functionaltests.FunctionalTestSpecification

class GreetingSpec extends FunctionalTestSpecification {

  def "Get greeting"() {
    when:
    def response = appActor.getGreeting()

    then:
    response.status == 200
    response.data.text == "Hello micronaut"
  }
}
