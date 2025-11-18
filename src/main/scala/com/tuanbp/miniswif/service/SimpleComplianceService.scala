package com.tuanbp.miniswif.service
import com.tuanbp.miniswif.domain.{ComplianceResult, ComplianceStatus}
import com.tuanbp.miniswif.repository.Device.DeviceRepository
import com.tuanbp.miniswif.repository.Policy.PolicyRepository

class SimpleComplianceService(deviceRepo: DeviceRepository, policyRepo: PolicyRepository) extends ComplianceService {

  private def isVersionOk(deviceVersion: String, minVersion: String): Boolean = {
    def parse(v: String): List[Int] = v.split("\\.").map(_.toInt).toList.map(part =>
      try
        part.toInt
      catch
        case _: NumberFormatException => 0
      )
    val dv = parse(deviceVersion)
    val mv = parse(minVersion)
    val pairs = dv.zipAll(mv, 0, 0)
    if(pairs.isEmpty) true
    else{
      val rest = pairs.dropWhile{case (d, m) => d == m}
      rest.headOption match {
        case Some((d, m)) => d >= m
        case None => true
      }
    }
  }

  override def runForDevice(id: String): List[ComplianceResult] = {
    val maybeDevice = deviceRepo.get(id)
    val device = maybeDevice.getOrElse(throw new RuntimeException(s"Device $id is not found"))
    val policies = policyRepo.all()
    val matchedPolicies = policies.filter(_.targetOs == device.os)
    matchedPolicies.map(policy => {
      val ok = isVersionOk(device.osVersion, policy.minVersion)
      val status = if (ok) ComplianceStatus.Pass else ComplianceStatus.Fail
      val reason = if (ok) "OS version is compliant" else s"Device OS version ${device.osVersion} is below required ${policy.name}"
      ComplianceResult(device, policy, status, reason)
    })
  }
}
