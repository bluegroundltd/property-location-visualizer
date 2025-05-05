package com.blueground.app.greeting

import spock.lang.Specification

class GreetingJobSpec extends Specification {
  GreetingService greetingService
  GreetingJob greetingJob

  def setup() {
    greetingService = new GreetingService()
    greetingJob = new GreetingJob(greetingService)
  }

  def "Execute greeting"() {
    when:
    greetingJob.execute()

    then:
    0 * _
  }
}
