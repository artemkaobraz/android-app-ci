package ciexample.buildapi

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.dsl.DependencyHandler
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class AndroidLibraryPlugin : Plugin<Project> {
  override fun apply(target: Project) {
    target.pluginManager.apply("com.android.library")

    val appVersion = target.resolveAppVersion()

    target.extensions.configure<LibraryExtension> {
      compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
      }

      buildFeatures {
        buildConfig = true
      }

      defaultConfig {
        buildConfigField("String", "APP_VERSION", "\"$appVersion\"")
      }

      buildTypes {
        debug {
          buildConfigField("String", "APP_VERSION", "\"$appVersion$DEBUG_POSTFIX\"")
        }
      }
    }
  }
}

fun Project.androidModule(
  namespace: String,
  configureDependencies: AndroidModuleDependencies.() -> Unit,
) {
  pluginManager.apply("ciexample.android-library")

  extensions.configure<LibraryExtension> {
    this.namespace = namespace
  }

  dependencies {
    AndroidModuleDependencies(this).configureDependencies()
  }
}

class AndroidModuleDependencies(dependencies: DependencyHandler) : DependencyHandler by dependencies {
  fun api(dependency: Any) {
    add("api", dependency)
  }

  fun implementation(dependency: Any) {
    add("implementation", dependency)
  }
}
