package com.tuanbp.miniswif.repository.Policy

import com.tuanbp.miniswif.domain.{DefinePolicyInput, Policy}

trait PolicyRepository {
  def all(): List[Policy]
  def get(id: String): Option[Policy]
  def define(input: DefinePolicyInput): Policy
}
