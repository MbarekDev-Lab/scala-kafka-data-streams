val scala3Version = "3.10.1"

lazy val root = project
  .in(file("."))
  .settings(
    name := "scala-kafka-data-streams",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies += "org.scalameta" %% "munit" % "1.3.7" % Test
  )

libraryDependencies ++= Seq(
  "org.apache.kafka" % "kafka-streams" % "4.4.0",
  "org.apache.kafka" % "kafka-streams-test-utils" % "4.4.0" % Test
)

libraryDependencies ++= Seq(
  "org.apache.kafka" % "kafka-clients" % "4.4.0",
  "org.slf4j" % "slf4j-simple" % "2.0.17"
)

organization := "io.github.mbarekdevlab"
