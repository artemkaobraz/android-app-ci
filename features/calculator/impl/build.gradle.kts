import ciexample.buildapi.androidModule

androidModule("com.ciexample.calculator.impl") {
  enableCompose()

  api(project(":features:calculator:api"))
}
