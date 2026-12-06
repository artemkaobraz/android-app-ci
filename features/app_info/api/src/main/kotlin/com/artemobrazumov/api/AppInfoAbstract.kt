package com.artemobrazumov.api

interface AppInfoAbstract {
  fun getBuildType(): String
  fun getVersion(): String
  fun isTesting(): Boolean
}