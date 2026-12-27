import ciexample.buildapi.DEBUG_POSTFIX
import ciexample.buildapi.resolveAppVersion

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
}

val appVersion = resolveAppVersion()

android {
  namespace = "com.ciexample.ciexample"

  defaultConfig {
    applicationId = "com.ciexample"
    minSdk = 24
    targetSdk = 37
    versionCode = 1
    versionName = appVersion
    buildConfigField("String", "APP_VERSION", "\"$appVersion\"")

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildTypes {
    debug {
      isDebuggable = true
      applicationIdSuffix = ".debug"
      versionNameSuffix = DEBUG_POSTFIX

      buildConfigField("String", "APP_VERSION", "\"$appVersion$DEBUG_POSTFIX\"")
    }

    release {
      signingConfig = signingConfigs.getByName("debug")
      optimization {
        enable = true
        packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
      }
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    buildConfig = true
    compose = true
  }
  lint {
    checkDependencies = true
  }
}

dependencies {
  implementation(platform(libs.androidx.compose.bom))
  implementation(libs.androidx.activity.compose)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  testImplementation(libs.junit)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)

  // app info
  debugImplementation(project(":features:app_info:stub")) // Stub is using when building debug app
  releaseImplementation(project(":features:app_info:impl")) // Impl is using when building release app

  // calculator
  implementation(project(":features:calculator:impl"))
}
