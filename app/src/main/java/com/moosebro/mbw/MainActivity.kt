package com.moosebro.mbw

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.moosebro.mbw.data.preferences.LanguagePreferences
import com.moosebro.mbw.ui.screen.WeatherScreen
import com.moosebro.mbw.ui.theme.MBWTheme
import com.moosebro.mbw.ui.viewmodel.WeatherViewModel
import com.moosebro.mbw.util.LocaleHelper
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    
    override fun attachBaseContext(newBase: Context) {
        val languagePreferences = LanguagePreferences(newBase)
        val selectedLanguage = runBlocking { languagePreferences.selectedLanguage.first() }
        val context = LocaleHelper.setLocale(newBase, selectedLanguage)
        super.attachBaseContext(context)
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MBWTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val viewModel: WeatherViewModel = viewModel()
                    val uiState by viewModel.uiState.collectAsState()
                    
                    // Пересоздаем активность при смене языка
                    if (uiState.selectedLanguage.isNotEmpty()) {
                        val languagePreferences = LanguagePreferences(this)
                        val currentLanguage = runBlocking { languagePreferences.selectedLanguage.first() }
                        LocaleHelper.setLocale(this, currentLanguage)
                    }
                    
                    WeatherScreen(viewModel = viewModel)
                }
            }
        }
    }
}
