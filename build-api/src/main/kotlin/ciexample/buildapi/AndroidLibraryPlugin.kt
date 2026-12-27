package ciexample.buildapi

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.artifacts.dsl.DependencyHandler
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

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
    AndroidModuleDependencies(
      project = this@androidModule,
      dependencies = this,
    ).configureDependencies()
  }
}

class AndroidModuleDependencies(
  private val project: Project,
  dependencies: DependencyHandler,
) : DependencyHandler by dependencies {
  fun enableCompose() {
    project.pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
    project.extensions.configure<LibraryExtension> {
      buildFeatures.compose = true
    }

    val libs = project.extensions.getByType<VersionCatalogsExtension>().named("libs")
    val composeBom = libs.findLibrary("androidx-compose-bom").get()
    val composeRuntime = libs.findLibrary("androidx-compose-runtime").get()
    val composeUi = libs.findLibrary("androidx-compose-ui").get()
    val composeMaterial = libs.findLibrary("androidx-compose-material3").get()
    val activityCompose = libs.findLibrary("androidx-activity-compose").get()
    val composeViewmodel = libs.findLibrary("androidx-lifecycle-viewmodel-compose").get()
    val composePreview = libs.findLibrary("androidx-compose-ui-tooling-preview").get()
    val composeTooling = libs.findLibrary("androidx-compose-ui-tooling").get()

    api(platform(composeBom))
    api(composeRuntime)
    api(composeUi)
    api(composeMaterial)
    api(activityCompose)
    api(composeViewmodel)
    implementation(composePreview)
    debugImplementation(composeTooling)
  }

  fun api(dependency: Any) {
    add("api", dependency)
  }

  fun implementation(dependency: Any) {
    add("implementation", dependency)
  }

  fun debugImplementation(dependency: Any) {
    add("debugImplementation", dependency)
  }
}
