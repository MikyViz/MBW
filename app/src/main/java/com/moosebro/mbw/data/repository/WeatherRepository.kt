package com.moosebro.mbw.data.repository

import android.content.Context
import com.moosebro.mbw.BuildConfig
import com.moosebro.mbw.R
import com.moosebro.mbw.data.api.RetrofitClient
import com.moosebro.mbw.data.model.WeatherResponse
import com.moosebro.mbw.data.preferences.LanguagePreferences
import kotlinx.coroutines.flow.first
import java.util.Locale

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

class WeatherRepository(private val context: Context) {
    private val apiService = RetrofitClient.weatherApiService
    private val languagePreferences = LanguagePreferences(context)

    private suspend fun getLanguageCode(): String {
        val selectedLanguage = languagePreferences.selectedLanguage.first()
        return when (selectedLanguage) {
            "system" -> when (Locale.getDefault().language) {
                "ru" -> "ru"
                "he", "iw" -> "en" // Используем английский для иврита
                else -> "en"
            }
            "ru" -> "ru"
            "en" -> "en"
            "he" -> "en" // Используем английский для иврита
            else -> "en"
        }
    }

    suspend fun getWeatherByCity(city: String): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeather(
                city = city,
                apiKey = BuildConfig.WEATHER_API_KEY,
                lang = getLanguageCode()
            )

            if (response.isSuccessful && response.body() != null) {
                Result.Success(response.body()!!)
            } else {
                Result.Error(context.getString(R.string.error_city_not_found))
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: context.getString(R.string.error_unknown))
        }
    }

    suspend fun getWeatherByCoordinates(lat: Double, lon: Double): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeatherByCoordinates(
                lat = lat,
                lon = lon,
                apiKey = BuildConfig.WEATHER_API_KEY,
                lang = getLanguageCode()
            )

            if (response.isSuccessful && response.body() != null) {
                Result.Success(response.body()!!)
            } else {
                Result.Error(context.getString(R.string.error_coordinates))
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: context.getString(R.string.error_unknown))
        }
    }
}

