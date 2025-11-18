package com.tuanbp.miniswif.domain

final case class RegisterDeviceInput(
                                      name:       String,
                                      ownerEmail: String,
                                      os:         OsType,
                                      osVersion:  String,
                                      tags:       List[String] = Nil
                                    )
