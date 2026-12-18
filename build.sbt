ThisBuild / scalaVersion := "2.13.12"

lazy val root = (project in file("."))
  .settings(
    name := "deps-merge-spike",
    libraryDependencies ++= Seq(
      "org.typelevel" %% "cats-core"   % "2.12.0",
      "io.circe"      %% "circe-core"  % "0.14.10",
      "org.slf4j"      % "slf4j-api"   % "2.0.12",
      "org.scalameta" %% "munit"       % "0.7.29" % Test
    )
  )
