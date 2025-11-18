package com.tuanbp.miniswif.domain

final case class Device(
                   id: String,
                   name: String,
                   ownerEmail:  String,
                   os: OsType,
                   osVersion:   String,
                   lastSeenAt:  Option[String],
                   tags:        List[String]
                 )
