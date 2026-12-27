package com.ciexample.calculator

import com.ciexample.calculator.CalculatePriceUseCase.Error.AmountTooLarge
import com.ciexample.calculator.CalculatePriceUseCase.Error.InvalidAmount
import com.ciexample.calculator.CalculatePriceUseCase.Error.InvalidPeopleCount
import com.ciexample.calculator.CalculatePriceUseCase.Error.InvalidTipPercentage
import com.ciexample.calculator.CalculatorScreenState.RoundingDirection
import java.math.BigDecimal
import java.math.RoundingMode

private val MAX_FINAL_AMOUNT = BigDecimal(Int.MAX_VALUE)

class CalculatePriceUseCase {

  fun execute(input: Input): CalculationResult {
    val amount = parseDecimalOrNull(input.amount)
    if (amount == null || amount.signum() <= 0) {
      return CalculationResult.Failure(InvalidAmount)
    }

    val peopleCount = input.peopleCount.trim().toIntOrNull()
    if (peopleCount == null || peopleCount <= 0) {
      return CalculationResult.Failure(InvalidPeopleCount)
    }

    val tipPercentage = if (input.tipEnabled && input.tipPercentage.isNotBlank()) {
      parseDecimalOrNull(input.tipPercentage)
        ?: return CalculationResult.Failure(InvalidTipPercentage)
    } else {
      BigDecimal.ZERO
    }

    val total = (amount + amount * tipPercentage.movePointLeft(2)).setScale(2, RoundingMode.HALF_UP)
    if (total > MAX_FINAL_AMOUNT) {
      return CalculationResult.Failure(AmountTooLarge)
    }

    val roundingMode = if (tipPercentage.signum() == 0 || input.roundingDirection == RoundingDirection.CEIL) {
      RoundingMode.CEILING
    } else {
      RoundingMode.FLOOR
    }
    val perPerson = total.divide(BigDecimal.valueOf(peopleCount.toLong()), 0, roundingMode).toInt()

    return CalculationResult.Success(
      output = Output(
        finalAmount = total,
        perPerson = perPerson,
      ),
    )
  }

  private fun parseDecimalOrNull(input: String): BigDecimal? {
    return normalizeDecimalInputOrNull(input.trim())?.replace(',', '.')?.toBigDecimalOrNull()
  }

  class Input(
    val amount: String,
    val peopleCount: String,
    val tipPercentage: String,
    val tipEnabled: Boolean,
    val roundingDirection: RoundingDirection,
  )

  class Output(
    val finalAmount: BigDecimal,
    val perPerson: Int,
  )

  sealed interface CalculationResult {
    data class Success(val output: Output) : CalculationResult
    data class Failure(val error: Error) : CalculationResult
  }

  sealed class Error(val errorMessage: String) {
    data object InvalidAmount : Error("Введите сумму больше нуля")
    data object InvalidPeopleCount : Error("Введите количество людей целым числом больше нуля")
    data object InvalidTipPercentage : Error("Введите корректный процент чаевых")
    data object AmountTooLarge : Error("Итоговая сумма слишком велика")
  }
}
