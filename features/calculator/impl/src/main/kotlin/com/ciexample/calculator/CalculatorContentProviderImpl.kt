package com.ciexample.calculator

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ciexample.calculator.api.CalculatorContentProvider

class CalculatorContentProviderImpl : CalculatorContentProvider {

  @Composable
  override fun provideContent() {
    val viewModel: CalculatorScreenViewModel = viewModel(key = "CalculatorScreenVM")
    CalculatorScreen(
      state = viewModel.state.collectAsStateWithLifecycle().value,
      onAction = viewModel::onAction,
    )
  }
}
