package com.ciexample.ciexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ciexample.app_info.AppInfo
import com.ciexample.calculator.CalculatorContentProviderImpl
import com.ciexample.ciexample.ui.theme.CiExampleTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      CiExampleTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          Column(
            modifier = Modifier
              .padding(innerPadding)
              .padding(16.dp),
          ) {
            CalculatorContentProviderImpl().provideContent()
            Spacer(modifier = Modifier.height(32.dp))
            AppInfo()
          }
        }
      }
    }
  }

  @Composable
  fun AppInfo() {
    Box(
      modifier = Modifier
        .fillMaxWidth(),
    ) {
      val infoText = "Type: ${AppInfo.getBuildType()}\n" +
        "Version: ${AppInfo.getVersion()}\n" +
        "Testing: ${AppInfo.isTesting()}"
      Text(
        modifier = Modifier
          .align(Alignment.Center),
        fontSize = 24.sp,
        textAlign = TextAlign.Center,
        text = infoText,
      )
    }
  }
}
