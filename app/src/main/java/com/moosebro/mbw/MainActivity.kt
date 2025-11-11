package com.moosebro.mbw

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.moosebro.mbw.ui.screen.WeatherScreen
import com.moosebro.mbw.ui.theme.MBWTheme
import com.moosebro.mbw.ui.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MBWTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val viewModel: WeatherViewModel = viewModel()
                    WeatherScreen(viewModel = viewModel)
                }
            }
        }
    }
}
