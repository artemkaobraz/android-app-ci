package ciexample.buildapi

import org.gradle.api.Project

const val DEBUG_POSTFIX = "-debug"

// TODO (#3): make app version resolver as a separate plugin
fun Project.resolveAppVersion(): String {
  return rootProject
    .file("app/app_version")
    .readText()
    .trim()
}