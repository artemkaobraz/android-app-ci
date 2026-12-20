plugins {
  `kotlin-dsl`
}

dependencies {
  compileOnly(libs.android.gradle.plugin)
  implementation(libs.spotless.gradle.plugin)
  implementation(libs.okio)
}

gradlePlugin {
  plugins {
    register("androidLibrary") {
      id = "ciexample.android-library"
      implementationClass = "ciexample.buildapi.AndroidLibraryPlugin"
    }
    register("kotlinLibrary") {
      id = "ciexample.kotlin-library"
      implementationClass = "ciexample.buildapi.KotlinLibraryPlugin"
    }
  }
}
