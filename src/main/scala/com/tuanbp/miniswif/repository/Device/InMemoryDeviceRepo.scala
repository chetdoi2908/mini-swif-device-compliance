package com.tuanbp.miniswif.repository.Device

import com.tuanbp.miniswif.domain.{Device, OsType, RegisterDeviceInput}

import java.time.Instant
import java.util.UUID
import scala.collection.mutable

class InMemoryDeviceRepo extends DeviceRepository {

  private val devices: mutable.Map[String, Device] = mutable.Map.empty
  private def nowString(): String = Instant.now().toString

  private def initSampleData(): Unit = {
    val d1 = Device(
      id         = "dev-1",
      name       = "Alice's MacBook",
      ownerEmail = "alice@acme.io",
      os         = OsType.MacOS,
      osVersion  = "14.5",
      lastSeenAt = Some(nowString()),
      tags       = List("laptop", "owner:alice")
    )
    val d2 = Device(
      id         = "dev-2",
      name       = "Bob's Windows",
      ownerEmail = "bob@acme.io",
      os         = OsType.Windows,
      osVersion  = "11.0",
      lastSeenAt = Some(nowString()),
      tags       = List("desktop", "owner:bob")
    )

    devices.update(d1.id, d1)
    devices.update(d2.id, d2)
  }
  initSampleData()

  override def all(): List[Device] = devices.values.toList.sortBy(_.id)

  override def get(id: String): Option[Device] = devices.get(id)
  
  override def register(input: RegisterDeviceInput): Device = {
    val id = s"dev-${UUID.randomUUID().toString.take(8)}"
    val device = Device(
      id         = id,
      name       = input.name,
      ownerEmail = input.ownerEmail,
      os         = input.os,
      osVersion  = input.osVersion,
      lastSeenAt = Some(nowString()),
      tags       = input.tags
    )
    devices.update(id, device)
    device
  }

  override def touch(id: String): Option[Device] = {
    devices.get(id).map { device =>
      val updatedDevice = device.copy(lastSeenAt = Some(nowString()))
      devices.update(id, updatedDevice)
      updatedDevice
    }
  }
}
