package com.blueground.functionaltests.greeting

trait GreetingActions {

  def getGreeting() {
    GreetingRequest greetingRequest = new GreetingRequest()
    submitRequest(greetingRequest)
  }
}
