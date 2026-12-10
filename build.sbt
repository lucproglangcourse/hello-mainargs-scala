name := "hello-mainargs-scala"

version := "0.1"

libraryDependencies ++= Seq(
  "com.lihaoyi" %% "mainargs" % "0.7.8",
  "org.scalameta" %% "munit" % "1.2.4" % Test
)

enablePlugins(JavaAppPackaging)
