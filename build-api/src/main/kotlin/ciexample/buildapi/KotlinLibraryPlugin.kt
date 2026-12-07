package ciexample.buildapi

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.dsl.DependencyHandler
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmExtension

class KotlinLibraryPlugin : Plugin<Project> {
  override fun apply(target: Project) {
    target.pluginManager.apply("java-library")
    target.pluginManager.apply("org.jetbrains.kotlin.jvm")

    target.extensions.configure<KotlinJvmExtension> {
      jvmToolchain(11)
    }
  }
}

fun Project.kotlinModule(
  configureDependencies: KotlinModuleDependencies.() -> Unit,
) {
  pluginManager.apply("ciexample.kotlin-library")

  dependencies {
    KotlinModuleDependencies(this).configureDependencies()
  }
}

class KotlinModuleDependencies(dependencies: DependencyHandler) : DependencyHandler by dependencies {
  fun api(dependency: Any) {
    add("api", dependency)
  }

  fun implementation(dependency: Any) {
    add("implementation", dependency)
  }
}
