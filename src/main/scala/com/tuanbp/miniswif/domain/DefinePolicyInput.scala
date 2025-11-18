package com.tuanbp.miniswif.domain

case class DefinePolicyInput(
                              name:        String,
                              targetOs:    OsType,
                              minVersion:  String,
                              critical:    Boolean,
                              description: Option[String]
                            )
