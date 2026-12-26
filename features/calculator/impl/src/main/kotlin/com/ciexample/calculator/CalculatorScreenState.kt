package com.ciexample.calculator

data class CalculatorScreenState(
  val amount: String,
  val peopleCount: String,
  val tipPercentage: String,
  val tipEnabled: Boolean,
  val roundingDirection: RoundingDirection,
  val result: CalculatePriceUseCase.CalculationResult?,
) {
  enum class RoundingDirection {
    FLOOR, CEIL
  }

  companion object {
    val EMPTY = CalculatorScreenState(
      amount = "",
      peopleCount = "",
      tipPercentage = "",
      roundingDirection = RoundingDirection.CEIL,
      tipEnabled = true,
      result = null,
    )
  }
}
