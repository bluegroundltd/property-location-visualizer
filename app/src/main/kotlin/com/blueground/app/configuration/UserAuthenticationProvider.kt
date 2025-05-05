package com.blueground.app.configuration

import io.micronaut.http.HttpRequest
import io.micronaut.security.authentication.AuthenticationFailed
import io.micronaut.security.authentication.AuthenticationProvider
import io.micronaut.security.authentication.AuthenticationRequest
import io.micronaut.security.authentication.AuthenticationResponse
import io.micronaut.security.authentication.UserDetails
import io.reactivex.Flowable
import javax.inject.Inject
import javax.inject.Singleton
import org.reactivestreams.Publisher

@Singleton
class UserAuthenticationProvider(
  @Inject val userStore: UserStore
) : AuthenticationProvider {

  override fun authenticate(
    httpRequest: HttpRequest<*>?,
    authenticationRequest: AuthenticationRequest<*, *>
  ): Publisher<AuthenticationResponse> {
    val username = authenticationRequest.identity as String
    val password = authenticationRequest.secret as String
    return if (password == userStore.getUserPassword(username)) {
      Flowable.just(UserDetails(username, listOf(userStore.getUserRole(username))))
    } else {
      Flowable.just(AuthenticationFailed())
    }
  }
}
