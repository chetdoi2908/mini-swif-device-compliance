package com.tuanbp.miniswif.domain

final case class Policy(
                   id:          String,
                   name:        String,
                   targetOs:    OsType,
                   minVersion:  String,
                   critical:    Boolean,
                   description: Option[String]
                 )
