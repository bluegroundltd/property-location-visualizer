package com.blueground.app.configuration

import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.Info

@OpenAPIDefinition(
  info = Info(
    title = "Micronaut Template App",
    version = "0.1",
    description = "Template API"
  )
)
class SwaggerConfiguration
