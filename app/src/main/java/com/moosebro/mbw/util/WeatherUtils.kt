package com.moosebro.mbw.util

/**
 * Утилиты для работы с погодными данными
 */
object WeatherUtils {

    /**
     * Преобразует температуру из Цельсия в Фаренгейт
     */
    fun celsiusToFahrenheit(celsius: Double): Double {
        return (celsius * 9/5) + 32
    }

    /**
     * Преобразует скорость ветра из м/с в км/ч
     */
    fun metersPerSecondToKmPerHour(mps: Double): Double {
        return mps * 3.6
    }

    /**
     * Определяет описание погоды на основе кода
     */
    fun getWeatherDescription(code: Int): String {
        return when (code) {
            in 200..232 -> "Гроза"
            in 300..321 -> "Морось"
            in 500..531 -> "Дождь"
            in 600..622 -> "Снег"
            in 701..781 -> "Туман"
            800 -> "Ясно"
            in 801..804 -> "Облачно"
            else -> "Неизвестно"
        }
    }

    /**
     * Определяет эмодзи для погодных условий
     */
    fun getWeatherEmoji(code: Int): String {
        return when (code) {
            in 200..232 -> "⛈️"
            in 300..321 -> "🌦️"
            in 500..531 -> "🌧️"
            in 600..622 -> "❄️"
            in 701..781 -> "🌫️"
            800 -> "☀️"
            801 -> "🌤️"
            802 -> "⛅"
            in 803..804 -> "☁️"
            else -> "🌈"
        }
    }

    /**
     * Форматирует давление в удобный формат
     */
    fun formatPressure(pressure: Int): String {
        return "$pressure гПа (${(pressure * 0.750062).toInt()} мм рт. ст.)"
    }

    /**
     * Определяет уровень UV на основе времени суток
     */
    fun getUVLevel(sunrise: Long, sunset: Long, currentTime: Long): String {
        return when {
            currentTime < sunrise || currentTime > sunset -> "Низкий"
            else -> "Средний"
        }
    }

    /**
     * Определяет направление ветра
     */
    fun getWindDirection(degrees: Int): String {
        return when (degrees) {
            in 0..22, in 338..360 -> "С"
            in 23..67 -> "СВ"
            in 68..112 -> "В"
            in 113..157 -> "ЮВ"
            in 158..202 -> "Ю"
            in 203..247 -> "ЮЗ"
            in 248..292 -> "З"
            in 293..337 -> "СЗ"
            else -> "?"
        }
    }

    /**
     * Определяет качество видимости
     */
    fun getVisibilityQuality(visibility: Int): String {
        return when {
            visibility >= 10000 -> "Отличная"
            visibility >= 5000 -> "Хорошая"
            visibility >= 2000 -> "Средняя"
            visibility >= 1000 -> "Плохая"
            else -> "Очень плохая"
        }
    }
}

