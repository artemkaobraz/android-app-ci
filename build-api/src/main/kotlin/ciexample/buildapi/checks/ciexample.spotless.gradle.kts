plugins {
  id("com.diffplug.spotless")
}

spotless {
  kotlin {
    val sourceDirs = subprojects.map { it.file("src") } + file("build-api/src")
    val kotlinSources = sourceDirs.map { sourceDir ->
      fileTree(sourceDir) {
        include("**/*.kt")
      }
    }

    target(kotlinSources)
    ktlint("1.8.0")
  }

  kotlinGradle {
    val moduleScripts = subprojects.map { it.buildFile }.filter { it.isFile }

    target(
      files(moduleScripts, "build-api/build.gradle.kts", "build-api/settings.gradle.kts"),
      fileTree("build-api/src") {
        include("**/*.gradle.kts")
      },
    )
    ktlint("1.8.0")
  }
}
