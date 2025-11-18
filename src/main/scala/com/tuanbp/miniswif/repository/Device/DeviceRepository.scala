package com.tuanbp.miniswif.repository.Device

import com.tuanbp.miniswif.domain.{Device, OsType, RegisterDeviceInput}


trait DeviceRepository {
  def all(): List[Device]
  def get(id: String): Option[Device]
  def register(input: RegisterDeviceInput): Device
  def touch(id: String): Option[Device]
}