package com.tuanbp.miniswif.service

import com.tuanbp.miniswif.domain.ComplianceResult

trait ComplianceService {
  def runForDevice(id: String): List[ComplianceResult]
}
