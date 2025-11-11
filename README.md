# MBW - Приложение Прогноза Погоды 🌦️

Простое и красивое Android приложение для просмотра текущей погоды в любом городе мира.

[![Android](https://img.shields.io/badge/Android-28%2B-green.svg)](https://developer.android.com/about/versions/pie)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue.svg)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-1.5-brightgreen.svg)](https://developer.android.com/jetpack/compose)

## ✨ Особенности

- 🔍 **Поиск погоды** по названию города
- 🌡️ **Текущая температура** и "ощущается как"
- 📊 **Детальная информация**: влажность, давление, скорость ветра, видимость
- 🌅 **Время восхода и заката** солнца
- 🎨 **Красивый UI** с градиентами и Material Design 3
- 🖼️ **Иконки погоды** от OpenWeatherMap
- 🇷🇺 **Русский язык** интерфейса и описаний
- ⚡ **Оптимизированная производительность** - нет ANR и лагов

## 🛠️ Технологии

| Технология | Назначение |
|-----------|-----------|
| **Kotlin** | Основной язык |
| **Jetpack Compose** | Modern UI toolkit |
| **MVVM** | Архитектурный паттерн |
| **Retrofit** | REST API клиент |
| **OkHttp** | HTTP логирование |
| **Coil** | Загрузка изображений |
| **Coroutines & Flow** | Асинхронность |
| **Material 3** | Дизайн система |

## 📋 Требования

- **Минимальная версия Android**: API 28 (Android 9.0 Pie)
- **Target SDK**: API 35 (Android 15)
- **Интернет соединение**: обязательно

## 🚀 Быстрый старт

### 1. Клонирование репозитория
```bash
git clone https://github.com/yourusername/MBW.git
cd MBW
```

### 2. Открыть в Android Studio
- Откройте проект в Android Studio Hedgehog (2023.1.1) или новее
- Дождитесь синхронизации Gradle
- Запустите на эмуляторе или устройстве

### 3. Сборка
```bash
# Debug сборка
.\gradlew assembleDebug

# Release сборка (требуется keystore)
.\gradlew bundleRelease
```

## 🔑 API Configuration

Приложение использует [OpenWeatherMap API](https://openweathermap.org/api):
- Бесплатный план (60 запросов/минуту)
- API Key встроен в `BuildConfig`
- Данные: текущая погода, иконки

## 📱 Использование

1. **Запуск**: При старте показывается погода для Москвы
2. **Поиск**: Введите название города в поле поиска
3. **Просмотр**: Нажмите Enter или иконку поиска
4. **Детали**: Прокрутите вниз для подробной информации

## 🔧 Исправление ANR

В версии 1.0 было исправлено зависание UI:
- ✅ Оптимизировано форматирование дат с `remember`
- ✅ Добавлен `StrictMode` для debug сборок
- ✅ Включена отладка корутин

Подробнее: [ANR_FIX.md](ANR_FIX.md)

## 📦 Публикация в Google Play

Полное руководство: [PUBLISH_GUIDE.md](PUBLISH_GUIDE.md)

Шаги:
1. Создать keystore для подписи
2. Настроить `keystore.properties`
3. Собрать AAB: `.\gradlew bundleRelease`
4. Загрузить в Google Play Console
5. Заполнить Store Listing
6. Отправить на проверку

## 📂 Структура проекта

```
app/
├── src/main/
│   ├── java/com/moosebro/mbw/
│   │   ├── data/
│   │   │   ├── api/          # Retrofit API
│   │   │   ├── model/        # Data классы
│   │   │   └── repository/   # Repository слой
│   │   ├── ui/
│   │   │   ├── screen/       # Compose UI
│   │   │   ├── theme/        # Material Theme
│   │   │   └── viewmodel/    # ViewModels
│   │   ├── util/             # Утилиты
│   │   ├── MainActivity.kt
│   │   └── MBWApplication.kt # Application класс
│   └── res/                  # Ресурсы
└── build.gradle.kts
```

## 🐛 Отладка

### Логи
```bash
adb logcat -v time | findstr "com.moosebro.mbw"
```

### StrictMode (только debug)
- Обнаруживает блокировки UI-потока
- Логи в Logcat с тегом `StrictMode`

### Android Profiler
- CPU Profiler для поиска bottleneck'ов
- Memory Profiler для утечек памяти

## 📄 Лицензия

MIT License - свободное использование и модификация

## 👤 Автор

**MooseBro**
- Package: `com.moosebro.mbw`
- Email: your-email@example.com

## 🤝 Вклад

Pull requests приветствуются! Для больших изменений создайте Issue.

## 📝 История версий

### v1.0.0 (2025-11-11)
- 🎉 Первый релиз
- ✅ Поиск погоды по городам
- ✅ Отображение текущей погоды
- ✅ Детальная информация
- ✅ Исправлен ANR
- ✅ Оптимизирована производительность

## 🔗 Полезные ссылки

- [OpenWeatherMap API](https://openweathermap.org/api)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io)
- [Android Developer Docs](https://developer.android.com)

---

⭐ Если проект понравился — поставьте звезду!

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

