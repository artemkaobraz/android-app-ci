plugins {
  `kotlin-dsl`
}

dependencies {
  compileOnly(libs.android.gradle.plugin)
}

gradlePlugin {
  plugins {
    register("androidLibrary") {
      id = "ciexample.android-library"
      implementationClass = "ciexample.buildapi.AndroidLibraryPlugin"
    }
  }
}