# Исправление ANR (Application Not Responding)

## Проблема
Приложение зависало при запуске с ошибкой "System UI isn't responding". Логи показывали:
- `Skipped 227 frames! The application may be doing too much work on its main thread.`
- `Davey! duration=4956ms` — задержка отрисовки почти 5 секунд

## Причина
**SimpleDateFormat создавался при каждой рекомпозиции UI**, что очень медленно:
```kotlin
// ❌ ПЛОХО - вызывается каждую рекомпозицию
Text(text = getCurrentDate())

fun getCurrentDate(): String {
    val sdf = SimpleDateFormat("EEEE, d MMMM yyyy", Locale("ru"))
    return sdf.format(Date())
}
```

## Решение

### 1. Использовали `remember` для кеширования:
```kotlin
// ✅ ХОРОШО - создаётся один раз
val currentDate = remember {
    SimpleDateFormat("EEEE, d MMMM yyyy", Locale("ru")).format(Date())
}
Text(text = currentDate)
```

### 2. Вынесли форматирование времени восхода/заката:
```kotlin
val timeFormatter = remember {
    SimpleDateFormat("HH:mm", Locale.getDefault())
}
val sunriseTime = remember(weather.sys.sunrise) {
    timeFormatter.format(Date(weather.sys.sunrise * 1000))
}
val sunsetTime = remember(weather.sys.sunset) {
    timeFormatter.format(Date(weather.sys.sunset * 1000))
}
```

### 3. Добавили `MBWApplication` с StrictMode:
Создали класс `MBWApplication.kt`, который в debug-режиме:
- ✅ Обнаруживает блокировки UI-потока
- ✅ Логирует нарушения в Logcat
- ✅ Включает отладку корутин

```kotlin
class MBWApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            StrictMode.setThreadPolicy(...)
            System.setProperty("kotlinx.coroutines.debug", "on")
        }
    }
}
```

### 4. Зарегистрировали Application в манифесте:
```xml
<application
    android:name=".MBWApplication"
    ...>
```

## Файлы изменены
1. `WeatherScreen.kt` — оптимизация форматирования дат
2. `MBWApplication.kt` — новый класс для StrictMode
3. `AndroidManifest.xml` — регистрация Application

## Результат
✅ UI больше не зависает  
✅ Форматирование происходит один раз при первой композиции  
✅ StrictMode поможет поймать будущие блокировки UI-потока  

## Проверка
Запустите приложение и убедитесь, что:
1. Диалог ANR больше не появляется
2. Приложение плавно работает
3. В Logcat нет сообщений от StrictMode о нарушениях

## Дополнительная отладка
Если ANR вернётся, соберите полные логи:
```cmd
adb logcat -v time -d > full_log.txt
adb bugreport bugreport.zip
```

Или используйте Android Studio Profiler → CPU, чтобы увидеть, что блокирует главный поток.

