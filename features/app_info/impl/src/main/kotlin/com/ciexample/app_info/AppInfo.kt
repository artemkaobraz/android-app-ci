package com.ciexample.app_info

import com.ciexample.app_info.api.AppInfoAbstract
import com.ciexample.app_info.impl.BuildConfig

object AppInfo : AppInfoAbstract {
  override fun getBuildType(): String {
    return BuildConfig.BUILD_TYPE
  }

  override fun getVersion(): String {
    return BuildConfig.APP_VERSION
  }

  override fun isTesting(): Boolean {
    return false
  }
}
