// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.android.library) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.jetbrains.kotlin.jvm) apply false
  id("ciexample.android-library") apply false
  id("ciexample.kotlin-library") apply false
  id("ciexample.spotless")
  id("ciexample.verification")
}
