package com.tuanbp.miniswif.graphql

import caliban.schema.Annotations.GQLDescription
import com.tuanbp.miniswif.domain.{ComplianceResult, DefinePolicyInput, Device, Policy, RegisterDeviceInput}
import com.tuanbp.miniswif.graphql.model.{ComplianceArgs, DeviceArgs}
import com.tuanbp.miniswif.repository.Device.DeviceRepository
import com.tuanbp.miniswif.repository.Policy.PolicyRepository
import com.tuanbp.miniswif.service.ComplianceService
import zio.ZIO

@GQLDescription("Mutations to register devices, define policies and trigger checks")
final case class Mutations(
                            registerDevice: RegisterDeviceInput => ZIO[Any, Nothing, Device],
                            definePolicy: DefinePolicyInput => ZIO[Any, Nothing, Policy],
                            touchDevice: DeviceArgs => ZIO[Any, Nothing, Option[Device]],
                            runCompliance: ComplianceArgs => ZIO[Any, Nothing, List[ComplianceResult]]
                          )

object Mutations {

  def fromServices(
                    deviceRepo: DeviceRepository,
                    policyRepo: PolicyRepository,
                    complianceService: ComplianceService
                  ): Mutations =
    Mutations(
      registerDevice =
        input => ZIO.succeed(deviceRepo.register(input)),
      definePolicy =
        input => ZIO.succeed(policyRepo.define(input)),
      touchDevice =
        args => ZIO.succeed(deviceRepo.touch(args.id)),
      runCompliance =
        args => ZIO.succeed(complianceService.runForDevice(args.deviceId))
    )
}
