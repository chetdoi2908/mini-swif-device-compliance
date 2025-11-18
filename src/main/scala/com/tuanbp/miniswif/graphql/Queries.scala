package com.tuanbp.miniswif.graphql

import caliban.schema.Annotations.GQLDescription
import com.tuanbp.miniswif.domain.{ComplianceResult, Device, Policy}
import com.tuanbp.miniswif.graphql.model.{ComplianceArgs, DeviceArgs}
import com.tuanbp.miniswif.repository.Device.DeviceRepository
import com.tuanbp.miniswif.repository.Policy.PolicyRepository
import com.tuanbp.miniswif.service.ComplianceService
import zio.ZIO

@GQLDescription("Queries to inspect devices, policies and compliance status")
final case class Queries(
                          devices: ZIO[Any, Throwable, List[Device]],
                          device: DeviceArgs => ZIO[Any, Throwable, Option[Device]],
                          policies: ZIO[Any, Throwable, List[Policy]],
                          complianceForDevice: ComplianceArgs  => ZIO[Any, Throwable, List[ComplianceResult]],
                        )

object Queries {

  def fromServices(
                    deviceRepo: DeviceRepository,
                    policyRepo: PolicyRepository,
                    complianceService: ComplianceService
                  ): Queries =
    Queries(
      devices = ZIO.succeed(deviceRepo.all()),
      device  = args => ZIO.succeed(deviceRepo.get(args.id)),
      policies = ZIO.succeed(policyRepo.all()),
      complianceForDevice =
        args => ZIO.succeed(complianceService.runForDevice(args.deviceId))
    )
}
