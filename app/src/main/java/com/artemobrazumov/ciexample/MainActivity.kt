package com.artemobrazumov.ciexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.artemobrazumov.app_info.AppInfo
import com.artemobrazumov.ciexample.ui.theme.CiExampleTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      CiExampleTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          Box(
            modifier = Modifier
              .fillMaxSize()
              .padding(innerPadding)
          ) {
            BuildConfig.APP_VERSION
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
    }
  }
}