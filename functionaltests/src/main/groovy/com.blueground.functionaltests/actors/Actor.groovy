package com.blueground.functionaltests.actors

import com.blueground.functionaltests.Request
import groovyx.net.http.RESTClient

abstract class Actor {
  RESTClient client

  def submitRequest(Request request) {
    request.client = client
    request.doExecute()
  }

  def setBasicAuthToken(String username, String password) {
    String basicAuthToken = generateBasicAuthToken(username, password)
    client.setHeaders([Authorization: "Basic ${basicAuthToken}"])
  }

  private static String generateBasicAuthToken(String username, String password) {
    return "$username:$password".bytes.encodeBase64()
  }
}
