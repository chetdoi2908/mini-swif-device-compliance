package com.tuanbp.miniswif.repository.Policy
import com.tuanbp.miniswif.domain.{DefinePolicyInput, Policy}

import java.util.UUID
import scala.collection.mutable

class InMemoryPolicyRepo extends PolicyRepository {

  private val policies: mutable.Map[String, Policy] =
    mutable.Map.empty

  override def all(): List[Policy] = policies.values.toList.sortBy(_.id)

  override def get(id: String): Option[Policy] = policies.get(id)

  override def define(input: DefinePolicyInput): Policy = {
    val id = s"pol-${UUID.randomUUID().toString.take(8)}"
    val policy = Policy(
      id          = id,
      name        = input.name,
      targetOs    = input.targetOs,
      minVersion  = input.minVersion,
      critical    = input.critical,
      description = input.description
    )
    policies.update(id, policy)
    policy
  }
}
