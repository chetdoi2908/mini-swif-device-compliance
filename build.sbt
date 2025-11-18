ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.4.1"

lazy val root = (project in file("."))
  .settings(
    name := "mini-swif-device-compliance",
    version := "0.1.0",
    scalacOptions ++= Seq("-Xmax-inlines", "512"),
    libraryDependencies ++= Seq(
      "dev.zio"               %% "zio"           % "2.1.7",
      "com.github.ghostdogpr" %% "caliban"       % "2.9.0",
      "com.github.ghostdogpr" %% "caliban-quick" % "2.9.0"
    )
  )