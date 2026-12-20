import ciexample.buildapi.androidModule

androidModule("com.ciexample.app_info.impl") {
  api(project(":features:app_info:api"))
}
