package com.moosebro.mbw.data.repository

import com.moosebro.mbw.BuildConfig
import com.moosebro.mbw.data.api.RetrofitClient
import com.moosebro.mbw.data.model.WeatherResponse

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

class WeatherRepository {
    private val apiService = RetrofitClient.weatherApiService

    suspend fun getWeatherByCity(city: String): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeather(
                city = city,
                apiKey = BuildConfig.WEATHER_API_KEY
            )

            if (response.isSuccessful && response.body() != null) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Город не найден или произошла ошибка")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Неизвестная ошибка")
        }
    }

    suspend fun getWeatherByCoordinates(lat: Double, lon: Double): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeatherByCoordinates(
                lat = lat,
                lon = lon,
                apiKey = BuildConfig.WEATHER_API_KEY
            )

            if (response.isSuccessful && response.body() != null) {
                Result.Success(response.body()!!)
            } else {
                Result.Error("Не удалось получить погоду по координатам")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Неизвестная ошибка")
        }
    }
}

