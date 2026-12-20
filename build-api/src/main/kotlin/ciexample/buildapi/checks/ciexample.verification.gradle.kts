import okio.Path.Companion.toPath

tasks {
  register("checkFeatureSourcesPath") {
    group = "verification"
    description = "Checks if the location of Kotlin sources of features is correct."

    val apiModule = "api"
    val commonSourcesPrefix = "src/main/kotlin/com/ciexample"

    // features/*/*
    val modules = subprojects.filter {
      it.parent?.parent?.name == "features"
    }

    val projectAbsolutePath = layout.projectDirectory.asFile

    val checks = modules.associate { module ->
      val moduleName = module.name
      val featureName = module.parent?.name
      val isApiModule = moduleName == apiModule
      val expectedSourcesDirectory = when {
        // Sources of api modules are located in features/{featureName}/{moduleName}/src/main/kotlin/com/ciexample/{featureName}/api
        isApiModule -> "features/$featureName/$moduleName/$commonSourcesPrefix/$featureName/$apiModule"
        // Sources of api modules are located in features/{featureName}/{moduleName}/src/main/kotlin/com/ciexample/{featureName}
        else -> "features/$featureName/$moduleName/$commonSourcesPrefix/$featureName"
      }

      val kotlinSources = module.fileTree("src/main") {
        include("**/*.kt")
      }

      module.path to (expectedSourcesDirectory to kotlinSources)
    }

    doLast {
      val allViolations = checks.flatMap { entry ->
        val modulePath = entry.key
        val (expectedSourcesDirectory, kotlinSources) = entry.value
        kotlinSources.mapNotNull {
          val relativePath = it.relativeTo(projectAbsolutePath).path
          if (!relativePath.startsWith(expectedSourcesDirectory)) {
            "Violation in ${modulePath}: file $relativePath is in incorrect directory. Expected: $expectedSourcesDirectory"
          } else {
            null
          }
        }
      }

      allViolations.joinToString("\n").takeIf { it.isNotBlank() }?.let {
        throw GradleException(it)
      }
    }
  }

  register("checkNoJavaIsUsed") {
    group = "verification"
    description = "Checks if java is not used in project."

    val checks = subprojects.associate { module ->
      val paths = module.fileTree("src") {
        include("**/*.kt", "**/*.java")
      }.map {
        it.path
      }

      module.path to paths
    }

    doLast {
      val packageViolations = checks.flatMap { entry ->
        val modulePath = entry.key
        val paths = entry.value

        val violatedDirectories = paths.mapNotNull { path ->
          val parent = path.toPath().parent ?: return@mapNotNull null
          val segments = parent.segments
          val javaSegmentIndex = segments.indexOf("java")
          if (javaSegmentIndex != -1) {
            segments.subList(0, javaSegmentIndex + 1).joinToString("/")
          } else {
            null
          }
        }.distinct()

        violatedDirectories.map { violatedDirectory ->
          "Violation in $modulePath: detected java sources package: $violatedDirectory"
        }
      }

      val sourceViolations = checks.flatMap { entry ->
        val modulePath = entry.key
        val paths = entry.value

        paths.mapNotNull { path ->
          val isJavaSource = path.endsWith(".java")
          if (isJavaSource) {
            "Violation in $modulePath: detected java source: $path"
          } else {
            null
          }
        }
      }

      val allViolations = packageViolations + sourceViolations

      allViolations.joinToString("\n").takeIf { it.isNotBlank() }?.let {
        throw GradleException(it)
      }
    }
  }
}

tasks.register("ciExampleChecks") {
  group = "verification"
  description = "Runs Kotlin style and source layout checks."

  dependsOn(
    "app:lintDebug",
    "app:lintRelease",
    "spotlessCheck",
    "checkFeatureSourcesPath",
    "checkNoJavaIsUsed",
  )
}
