package com.tuanbp.miniswif

import zio.*
import zio.http.*
import caliban.quick.*
import caliban.GraphiQLHandler
import com.tuanbp.miniswif.graphql.Api
import com.tuanbp.miniswif.repository.Device.InMemoryDeviceRepo
import com.tuanbp.miniswif.repository.Policy.InMemoryPolicyRepo
import com.tuanbp.miniswif.service.SimpleComplianceService

object Main extends ZIOAppDefault {

  override def run: URIO[Any, ExitCode] = {

    val deviceRepo        = new InMemoryDeviceRepo
    val policyRepo        = new InMemoryPolicyRepo
    val complianceService = new SimpleComplianceService(deviceRepo, policyRepo)

    val api = Api.makeApi(deviceRepo, policyRepo, complianceService)

    val httpRoutes =
      for {
        handlers <- api.handlers
        // handler GraphiQL “chính thống”
        graphiql  = GraphiQLHandler.handler(
          apiPath      = "/api/graphql",
          graphiqlPath = "/graphiql"
        )
        routes = Routes(
          Method.ANY / "api" / "graphql" -> handlers.api,
          Method.GET / "graphiql"        -> graphiql
        )
      } yield routes

    httpRoutes
      .flatMap(_.serve[Any].provide(Server.defaultWithPort(8080)))
      .exitCode
  }
}
