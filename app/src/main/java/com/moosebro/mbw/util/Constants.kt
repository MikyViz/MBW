package com.moosebro.mbw.util

/**
 * Константы приложения
 */
object Constants {

    // Города по умолчанию для быстрого доступа
    val DEFAULT_CITIES = listOf(
        "Moscow",
        "Saint Petersburg",
        "London",
        "New York",
        "Tokyo",
        "Paris",
        "Berlin",
        "Rome"
    )

    // Русские названия городов
    val CITY_NAMES_RU = mapOf(
        "Moscow" to "Москва",
        "Saint Petersburg" to "Санкт-Петербург",
        "London" to "Лондон",
        "New York" to "Нью-Йорк",
        "Tokyo" to "Токио",
        "Paris" to "Париж",
        "Berlin" to "Берлин",
        "Rome" to "Рим"
    )

    // Настройки по умолчанию
    const val DEFAULT_CITY = "Moscow"
    const val CACHE_DURATION_MINUTES = 10
    const val REQUEST_TIMEOUT_SECONDS = 30

    // Форматы
    const val DATE_FORMAT = "EEEE, d MMMM yyyy"
    const val TIME_FORMAT = "HH:mm"

    // Единицы измерения
    const val UNITS_METRIC = "metric"
    const val UNITS_IMPERIAL = "imperial"

    // Языки
    const val LANG_RU = "ru"
    const val LANG_EN = "en"
}

