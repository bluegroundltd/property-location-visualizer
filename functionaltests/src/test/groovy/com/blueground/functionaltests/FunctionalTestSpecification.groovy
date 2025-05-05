package com.blueground.functionaltests

import com.blueground.functionaltests.actors.AppActor
import spock.lang.Shared
import spock.lang.Specification

/**
 * Specification class of functional tests
 */
class FunctionalTestSpecification extends Specification implements FunctionalTestSpecHelper {

  @Shared
  AppActor appActor

  def setupSpec() {
    appActor = new AppActor()
  }

}
