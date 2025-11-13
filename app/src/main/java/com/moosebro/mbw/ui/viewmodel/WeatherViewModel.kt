package com.moosebro.mbw.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.moosebro.mbw.data.model.WeatherResponse
import com.moosebro.mbw.data.preferences.LanguagePreferences
import com.moosebro.mbw.data.repository.Result
import com.moosebro.mbw.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class WeatherUiState(
    val isLoading: Boolean = false,
    val weather: WeatherResponse? = null,
    val error: String? = null,
    val selectedLanguage: String = "system",
    val shouldRecreateActivity: Boolean = false
)

class WeatherViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = WeatherRepository(application.applicationContext)
    private val languagePreferences = LanguagePreferences(application.applicationContext)

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    init {
        // Загружаем сохраненный язык
        viewModelScope.launch {
            languagePreferences.selectedLanguage.collect { language ->
                _uiState.value = _uiState.value.copy(selectedLanguage = language)
            }
        }
        // Загружаем погоду для Москвы по умолчанию
        getWeather("Moscow")
    }

    fun setLanguage(language: String) {
        viewModelScope.launch {
            languagePreferences.setLanguage(language)
            _uiState.value = _uiState.value.copy(
                selectedLanguage = language,
                shouldRecreateActivity = true
            )
        }
    }
    
    fun onActivityRecreated() {
        _uiState.value = _uiState.value.copy(shouldRecreateActivity = false)
    }

    fun getWeather(city: String) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState(isLoading = true)

            when (val result = repository.getWeatherByCity(city)) {
                is Result.Success -> {
                    _uiState.value = WeatherUiState(
                        isLoading = false,
                        weather = result.data
                    )
                }
                is Result.Error -> {
                    _uiState.value = WeatherUiState(
                        isLoading = false,
                        error = result.message
                    )
                }
                is Result.Loading -> {
                    _uiState.value = WeatherUiState(isLoading = true)
                }
            }
        }
    }

    fun getWeatherByCoordinates(lat: Double, lon: Double) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState(isLoading = true)

            when (val result = repository.getWeatherByCoordinates(lat, lon)) {
                is Result.Success -> {
                    _uiState.value = WeatherUiState(
                        isLoading = false,
                        weather = result.data
                    )
                }
                is Result.Error -> {
                    _uiState.value = WeatherUiState(
                        isLoading = false,
                        error = result.message
                    )
                }
                is Result.Loading -> {
                    _uiState.value = WeatherUiState(isLoading = true)
                }
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

