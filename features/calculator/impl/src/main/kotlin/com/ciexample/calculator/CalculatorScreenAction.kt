package com.ciexample.calculator

import com.ciexample.calculator.CalculatorScreenState.RoundingDirection

sealed interface CalculatorScreenAction {
  data class ChangeAmount(val amount: String) : CalculatorScreenAction
  data class ChangePeople(val people: String) : CalculatorScreenAction
  data class ToggleTip(val isEnabled: Boolean) : CalculatorScreenAction
  data class ChangeTip(val tip: String) : CalculatorScreenAction
  data class ChangeRoundingDirection(val roundingDirection: RoundingDirection) : CalculatorScreenAction
  data object Calculate : CalculatorScreenAction
}
