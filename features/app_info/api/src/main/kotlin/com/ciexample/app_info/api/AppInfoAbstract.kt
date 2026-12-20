package com.ciexample.app_info.api

interface AppInfoAbstract {
  fun getBuildType(): String
  fun getVersion(): String
  fun isTesting(): Boolean
}
