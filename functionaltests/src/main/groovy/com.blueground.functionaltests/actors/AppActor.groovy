package com.blueground.functionaltests.actors

import com.blueground.functionaltests.SpecContext
import com.blueground.functionaltests.greeting.GreetingActions
import groovyx.net.http.ContentType
import groovyx.net.http.RESTClient

class AppActor extends Actor implements GreetingActions {

  AppActor() {
    client = new RESTClient(SpecContext.appUrl, ContentType.JSON)
    setBasicAuthToken(SpecContext.appUsername, SpecContext.appPassword)
  }
}
