package com.ciexample.calculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ciexample.calculator.CalculatePriceUseCase.Input
import com.ciexample.calculator.CalculatorScreenAction.Calculate
import com.ciexample.calculator.CalculatorScreenAction.ChangeAmount
import com.ciexample.calculator.CalculatorScreenAction.ChangePeople
import com.ciexample.calculator.CalculatorScreenAction.ChangeRoundingDirection
import com.ciexample.calculator.CalculatorScreenAction.ChangeTip
import com.ciexample.calculator.CalculatorScreenAction.ToggleTip
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CalculatorScreenViewModel : ViewModel() {

  val state: StateFlow<CalculatorScreenState>
    field = MutableStateFlow(CalculatorScreenState.EMPTY)

  private val calculatePriceUseCase = CalculatePriceUseCase()

  fun onAction(action: CalculatorScreenAction) {
    viewModelScope.launch {
      when (action) {
        is ChangeAmount -> {
          state.update { state ->
            val amount = normalizeDecimalInputOrNull(action.amount) ?: state.amount
            state.copy(amount = amount)
          }
        }

        is ChangePeople -> {
          state.update { state ->
            val people = normalizeDecimalInputOrNull(action.people) ?: state.peopleCount
            state.copy(peopleCount = people)
          }
        }

        is ChangeTip -> {
          state.update { state ->
            val tipPercentage = normalizeDecimalInputOrNull(action.tip) ?: state.tipPercentage
            state.copy(tipPercentage = tipPercentage)
          }
        }

        is ToggleTip -> {
          state.update { state ->
            state.copy(tipEnabled = action.isEnabled)
          }
        }

        is ChangeRoundingDirection -> {
          state.update { state ->
            state.copy(roundingDirection = action.roundingDirection)
          }
        }

        Calculate -> {
          val current = state.value
          val result = calculatePriceUseCase.execute(
            Input(
              amount = current.amount,
              peopleCount = current.peopleCount,
              tipPercentage = current.tipPercentage,
              tipEnabled = current.tipEnabled,
              roundingDirection = current.roundingDirection,
            ),
          )
          state.update { state ->
            state.copy(result = result)
          }
        }
      }
    }
  }
}
