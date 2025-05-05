package com.blueground.app.greeting

import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Get
import io.micronaut.security.annotation.Secured
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses

@Secured(value = ["ADMIN"])
@Controller("/api/greeting")
class GreetingController(
  private val greetingService: GreetingService
) {

  @Get
  @Operation(summary = "Get greeting", description = "A greeting is returned")
  @ApiResponses(
    ApiResponse(description = "Returns a greeting object", content = [Content(mediaType = "application/json")]),
    ApiResponse(responseCode = "400", description = "Bad request"),
    ApiResponse(responseCode = "404", description = "Path not found")
  )
  fun get(): Greeting {
    return greetingService.greeting()
  }
}
