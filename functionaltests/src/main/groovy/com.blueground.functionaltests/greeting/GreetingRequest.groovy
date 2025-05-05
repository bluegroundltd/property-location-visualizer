package com.blueground.functionaltests.greeting

import com.blueground.functionaltests.Request
import com.blueground.functionaltests.SpecContext
import groovyx.net.http.RESTClient

class GreetingRequest implements Request {
  RESTClient client
  String path = SpecContext.apiPath + "/greeting"

  @Override
  def doExecute() {
    client.get(path: path)
  }
}
