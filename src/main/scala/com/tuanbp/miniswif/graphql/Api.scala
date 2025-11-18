package com.tuanbp.miniswif.graphql

import caliban.{GraphQL, RootResolver, graphQL}
import com.tuanbp.miniswif.repository.Device.DeviceRepository
import com.tuanbp.miniswif.repository.Policy.PolicyRepository
import com.tuanbp.miniswif.service.ComplianceService
import zio.*
import caliban.*

import caliban.schema.Schema.auto.*
import caliban.schema.ArgBuilder.auto.*

object Api {

 def makeApi(
              deviceRepo: DeviceRepository,
              policyRepo: PolicyRepository,
              complianceService: ComplianceService
            ): GraphQL[Any] = {

  val queries = Queries.fromServices(deviceRepo, policyRepo, complianceService)
  val mutations = Mutations.fromServices(deviceRepo, policyRepo, complianceService)

  graphQL(
   RootResolver(
    queries,
    mutations
   )
  )
 }
}
