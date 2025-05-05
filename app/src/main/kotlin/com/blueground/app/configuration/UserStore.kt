package com.blueground.app.configuration

import io.micronaut.context.annotation.ConfigurationProperties
import io.micronaut.core.convert.format.MapFormat

@ConfigurationProperties("credentials")
class UserStore {

  @MapFormat
  var users = mutableMapOf<String, String>()

  @MapFormat
  var roles = mutableMapOf<String, String>()

  fun getUserPassword(username: String): String? {
    return users[username]
  }

  fun getUserRole(username: String): String? {
    return roles[username]
  }
}
