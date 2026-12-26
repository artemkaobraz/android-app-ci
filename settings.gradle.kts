includeBuild("build-api")

pluginManagement {
  plugins {
    // MUST be in sync with agp version
    id("com.android.settings") version "9.4.1" apply false
  }
  repositories {
    google {
      content {
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("androidx.*")
      }
    }
    mavenCentral()
    gradlePluginPortal()
  }
}
plugins {
  id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
  id("com.android.settings")
}

android {
  compileSdk {
    version = release(37)
  }
  minSdk {
    version = release(24)
  }
}
dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    google()
    mavenCentral()
  }
}

rootProject.name = "Ci Example"
include(":app")
include(":features:app_info:api")
include(":features:app_info:impl")
include(":features:app_info:stub")
include(":features:calculator:api")
include(":features:calculator:impl")
