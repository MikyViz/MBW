# MBW - Приложение Прогноза Погоды

Android приложение для просмотра погоды с использованием OpenWeatherMap API.

## 🌦️ Особенности

- ✅ Поиск погоды по названию города
- ✅ Отображение текущей температуры и "ощущается как"
- ✅ Детальная информация: влажность, давление, скорость ветра, видимость
- ✅ Время восхода и заката солнца
- ✅ Красивый градиентный UI с Material Design 3
- ✅ Иконки погоды от OpenWeatherMap
- ✅ Русский язык интерфейса и описаний погоды

## 🛠️ Технологии

- **Kotlin** - основной язык программирования
- **Jetpack Compose** - современный UI toolkit
- **MVVM Architecture** - архитектурный паттерн
- **Retrofit** - HTTP клиент для работы с API
- **OkHttp** - логирование сетевых запросов
- **Coil** - загрузка изображений
- **Coroutines & Flow** - асинхронное программирование
- **Material Design 3** - дизайн система

## 📋 Требования

- Android API 28+ (Android 9.0 Pie)
- Интернет соединение

## 🔑 API Configuration

Приложение использует OpenWeatherMap API:
- API Key: `1e79072404f93c5b88c1afe026dbda5d`
- Base URL: `https://api.openweathermap.org/data/2.5/`
- Image URL: `https://openweathermap.org/img/wn/`

## 🚀 Запуск

1. Клонировать репозиторий
2. Открыть проект в Android Studio
3. Синхронизировать Gradle
4. Запустить приложение на эмуляторе или устройстве

## 📱 Использование

1. При запуске приложение показывает погоду для Москвы
2. Введите название города в поле поиска
3. Нажмите на иконку поиска или Enter
4. Просмотрите детальную информацию о погоде

## 📦 Структура проекта

```
app/src/main/java/com/moosebro/mbw/
├── data/
│   ├── api/
│   │   ├── WeatherApiService.kt      # API интерфейс
│   │   └── RetrofitClient.kt         # Retrofit конфигурация
│   ├── model/
│   │   └── WeatherResponse.kt        # Data классы
│   └── repository/
│       └── WeatherRepository.kt      # Репозиторий для работы с данными
├── ui/
│   ├── screen/
│   │   └── WeatherScreen.kt          # Главный экран UI
│   ├── viewmodel/
│   │   └── WeatherViewModel.kt       # ViewModel
│   └── theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
└── MainActivity.kt                    # Главная Activity
```

## 🎨 UI/UX

- Градиентный фон в синих тонах
- Белые полупрозрачные карточки
- Крупные читаемые шрифты
- Эмодзи для визуального оформления
- Плавные анимации

## 📄 Лицензия

Это учебный проект для демонстрации работы с OpenWeatherMap API.

---

**MooseBro Weather** - Сделано с ❤️ в 2025

