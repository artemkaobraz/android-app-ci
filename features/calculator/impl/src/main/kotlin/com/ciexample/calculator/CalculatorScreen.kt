package com.ciexample.calculator

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ciexample.calculator.CalculatePriceUseCase.CalculationResult
import com.ciexample.calculator.CalculatePriceUseCase.CalculationResult.Failure
import com.ciexample.calculator.CalculatePriceUseCase.CalculationResult.Success
import com.ciexample.calculator.CalculatorScreenState.RoundingDirection

@Composable
internal fun CalculatorScreen(
  modifier: Modifier = Modifier,
  state: CalculatorScreenState,
  onAction: (CalculatorScreenAction) -> Unit,
) {

  val roundingOptions = listOf(
    RoundingDirection.CEIL to "Округлять вверх",
    RoundingDirection.FLOOR to "Округлять вниз",
  )

  Column(
    modifier = modifier
      .fillMaxWidth(),
  ) {
    TextField(
      modifier = Modifier
        .fillMaxWidth(),
      value = state.amount,
      onValueChange = { newAmount ->
        onAction(CalculatorScreenAction.ChangeAmount(newAmount))
      },
      label = {
        Text(text = "Сумма (руб.)")
      },
      singleLine = true,
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
    )
    Spacer(modifier = Modifier.height(8.dp))
    TextField(
      modifier = Modifier
        .fillMaxWidth(),
      value = state.peopleCount,
      onValueChange = { newPeople ->
        onAction(CalculatorScreenAction.ChangePeople(newPeople))
      },
      label = {
        Text(text = "Количество людей")
      },
      singleLine = true,
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    )
    Spacer(modifier = Modifier.height(8.dp))
    Row(
      modifier = Modifier.fillMaxWidth(),
    ) {
      Checkbox(
        checked = state.tipEnabled,
        onCheckedChange = { isChecked ->
          onAction(CalculatorScreenAction.ToggleTip(isChecked))
        },

        )
      Text(
        text = "Добавить чаевые",
        modifier = Modifier
          .align(Alignment.CenterVertically),
      )
    }
    TextField(
      modifier = Modifier
        .fillMaxWidth(),
      value = state.tipPercentage,
      onValueChange = { newTip ->
        onAction(CalculatorScreenAction.ChangeTip(newTip))
      },
      label = {
        Text(text = "Чаевые (%)")
      },
      singleLine = true,
      keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
      enabled = state.tipEnabled,
    )
    Spacer(modifier = Modifier.height(8.dp))
    SingleChoiceSegmentedButtonRow(
      modifier = Modifier
        .fillMaxWidth(),
    ) {
      roundingOptions.forEachIndexed { index, pair ->
        val direction = pair.first
        val label = pair.second
        SegmentedButton(
          selected = state.roundingDirection == direction,
          onClick = {
            onAction(CalculatorScreenAction.ChangeRoundingDirection(direction))
          },
          label = {
            Text(text = label)
          },
          shape = when (index) {
            0 -> {
              RoundedCornerShape(16.dp, 0.dp, 0.dp, 16.dp)
            }

            roundingOptions.size - 1 -> {
              RoundedCornerShape(0.dp, 16.dp, 16.dp, 0.dp)
            }

            else -> {
              RoundedCornerShape(0.dp, 0.dp, 0.dp, 0.dp)
            }
          },
        )
      }
    }
    Spacer(modifier = Modifier.height(8.dp))
    Button(
      modifier = Modifier
        .fillMaxWidth(),
      onClick = {
        onAction(CalculatorScreenAction.Calculate)
      },
    ) {
      Text(text = "Рассчитать")
    }

    FormResult(state.result)
  }
}

@Composable
private fun FormResult(
  result: CalculationResult?,
) {
  when (result) {
    is Failure -> {
      Text(
        modifier = Modifier.fillMaxWidth(),
        text = result.error.errorMessage,
        color = MaterialTheme.colorScheme.error,
        textAlign = TextAlign.Center,
      )
    }

    is Success -> {
      val finalAmount = result.output.finalAmount.stripTrailingZeros().toPlainString().replace('.', ',')
      Text(
        modifier = Modifier.fillMaxWidth(),
        text = "Сумма с чаевыми: $finalAmount руб\nНа человека: ${result.output.perPerson} руб",
        textAlign = TextAlign.Center,
      )
    }

    null -> Unit
  }
}

@Composable
@Preview(showBackground = true)
private fun CalculatorPreview() {
  CalculatorScreen(
    state = CalculatorScreenState.EMPTY,
    onAction = {},
  )
}
