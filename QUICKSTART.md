# 🚀 Быстрый старт - MBW Weather App

## Что уже готово ✅

### 1. Архитектура MVVM
- ✅ **Model**: `WeatherResponse.kt` - модели данных
- ✅ **View**: `WeatherScreen.kt` - UI экран
- ✅ **ViewModel**: `WeatherViewModel.kt` - бизнес-логика

### 2. Слой данных
- ✅ **API Service**: `WeatherApiService.kt` - Retrofit интерфейс
- ✅ **Retrofit Client**: `RetrofitClient.kt` - настройка HTTP клиента
- ✅ **Repository**: `WeatherRepository.kt` - работа с данными

### 3. UI Компоненты
- ✅ Поиск городов
- ✅ Отображение текущей погоды
- ✅ Температура и "ощущается как"
- ✅ Детальная информация (влажность, давление, ветер, видимость)
- ✅ Восход/закат солнца
- ✅ Иконки погоды
- ✅ Градиентный дизайн

### 4. Конфигурация
- ✅ API Key встроен в BuildConfig
- ✅ Разрешения на интернет
- ✅ Все зависимости добавлены

## Запуск проекта 🏃

### Вариант 1: Android Studio (рекомендуется)
```
1. File → Open → выбрать папку MBW
2. Дождаться синхронизации Gradle
3. Run → Run 'app' (Shift+F10)
```

### Вариант 2: Командная строка
```bash
# Сборка проекта
gradlew.bat assembleDebug

# Установка на устройство
gradlew.bat installDebug
```

## Структура проекта 📁

```
MBW/
├── app/src/main/java/com/moosebro/mbw/
│   ├── MainActivity.kt                    # Главная Activity
│   ├── data/
│   │   ├── api/
│   │   │   ├── WeatherApiService.kt      # API endpoints
│   │   │   └── RetrofitClient.kt         # HTTP клиент
│   │   ├── model/
│   │   │   └── WeatherResponse.kt        # Data классы
│   │   └── repository/
│   │       └── WeatherRepository.kt      # Репозиторий
│   ├── ui/
│   │   ├── screen/
│   │   │   └── WeatherScreen.kt          # Главный экран
│   │   ├── viewmodel/
│   │   │   └── WeatherViewModel.kt       # ViewModel
│   │   └── theme/                        # Тема приложения
│   └── util/
│       ├── WeatherUtils.kt               # Утилиты
│       └── Constants.kt                  # Константы
```

## Основные зависимости 📦

```kotlin
// Retrofit - HTTP клиент
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// OkHttp - Логирование
implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")

// Coil - Загрузка изображений
implementation("io.coil-kt:coil-compose:2.4.0")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4")
```

## API Configuration 🔑

```kotlin
// В app/build.gradle.kts:
buildConfigField("String", "WEATHER_API_KEY", "\"1e79072404f93c5b88c1afe026dbda5d\"")
buildConfigField("String", "BASE_URL", "\"https://api.openweathermap.org/data/2.5/\"")
buildConfigField("String", "IMG_URL", "\"https://openweathermap.org/img/wn/\"")
```

## Примеры использования 💡

### Поиск погоды по городу:
```kotlin
viewModel.getWeather("Moscow")
viewModel.getWeather("London")
viewModel.getWeather("New York")
```

### Получение состояния:
```kotlin
val uiState by viewModel.uiState.collectAsState()

when {
    uiState.isLoading -> // Показать загрузку
    uiState.error != null -> // Показать ошибку
    uiState.weather != null -> // Показать погоду
}
```

## Возможные улучшения 🎯

### Фаза 1 (Базовые):
- [ ] Сохранение последнего города в SharedPreferences
- [ ] Список избранных городов
- [ ] Поддержка темной/светлой темы
- [ ] Swipe to refresh

### Фаза 2 (Расширенные):
- [ ] Прогноз на 5 дней
- [ ] Почасовой прогноз
- [ ] Виджет на главный экран
- [ ] Push-уведомления о погоде

### Фаза 3 (Продвинутые):
- [ ] Геолокация для автоопределения города
- [ ] Карта осадков
- [ ] Графики изменения температуры
- [ ] Offline режим с кешированием

## Тестирование 🧪

### Тестовые города:
- ✅ Moscow (Москва)
- ✅ London (Лондон)
- ✅ Paris (Париж)
- ✅ Tokyo (Токио)
- ✅ New York (Нью-Йорк)

### Проверить:
1. Поиск работает корректно
2. Иконки погоды загружаются
3. Все данные отображаются
4. Ошибки обрабатываются корректно
5. UI адаптируется под разные размеры экрана

## Важные файлы 📝

| Файл | Назначение |
|------|-----------|
| `MainActivity.kt` | Точка входа приложения |
| `WeatherScreen.kt` | Основной UI экран |
| `WeatherViewModel.kt` | Управление состоянием |
| `WeatherRepository.kt` | Получение данных |
| `RetrofitClient.kt` | HTTP клиент |
| `AndroidManifest.xml` | Разрешения и конфигурация |
| `build.gradle.kts` | Зависимости |

## Отладка 🐛

### Логи Retrofit:
```kotlin
// Уже включено в RetrofitClient.kt
HttpLoggingInterceptor().apply {
    level = HttpLoggingInterceptor.Level.BODY
}
```

### Проверка API ответа:
```bash
# Тест API напрямую:
curl "https://api.openweathermap.org/data/2.5/weather?q=Moscow&appid=1e79072404f93c5b88c1afe026dbda5d&units=metric&lang=ru"
```

## Полезные команды 🛠️

```bash
# Очистка проекта
gradlew.bat clean

# Сборка Debug версии
gradlew.bat assembleDebug

# Сборка Release версии
gradlew.bat assembleRelease

# Запуск тестов
gradlew.bat test

# Установка на устройство
gradlew.bat installDebug
```

---

## 🎉 Всё готово!

Приложение полностью настроено и готово к запуску!

**Следующий шаг:** Откройте проект в Android Studio и нажмите Run! 🚀

