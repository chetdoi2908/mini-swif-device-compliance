package com.tuanbp.miniswif.domain

final case class ComplianceResult(
                             device: Device,
                             policy: Policy,
                             status: ComplianceStatus,
                             reason: String
                           )
