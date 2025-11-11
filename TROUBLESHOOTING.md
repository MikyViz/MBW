# 🔧 Решение проблем - MBW Weather

## Частые проблемы и решения

### ❌ Проблема: "Unresolved reference: BuildConfig"

**Причина:** Проект не собран, BuildConfig ещё не сгенерирован.

**Решение:**
```
1. Build → Clean Project
2. Build → Rebuild Project
3. Дождаться завершения сборки
```

---

### ❌ Проблема: "Unresolved reference: retrofit2/okhttp3/coil"

**Причина:** Gradle не синхронизирован, зависимости не загружены.

**Решение:**
```
1. File → Sync Project with Gradle Files
2. Или: gradlew.bat build --refresh-dependencies
3. Дождаться загрузки всех библиотек
```

---

### ❌ Проблема: "compileSdk version mismatch"

**Причина:** Некоторые библиотеки требуют более новый SDK.

**Решение:**
Уже исправлено! В `app/build.gradle.kts`:
```kotlin
compileSdk = 35
targetSdk = 35
```

---

### ❌ Проблема: "Unresolved reference: collectAsState"

**Причина:** Неправильный импорт.

**Решение:**
Уже исправлено! Используем:
```kotlin
import androidx.compose.runtime.collectAsState
```

Вместо:
```kotlin
import androidx.lifecycle.compose.collectAsStateWithLifecycle
```

---

### ❌ Проблема: Приложение падает при запуске

**Причина 1:** Нет интернета или разрешения не добавлены.

**Решение:**
Проверьте `AndroidManifest.xml`:
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

**Причина 2:** API ключ неверный.

**Решение:**
Проверьте API ключ в `app/build.gradle.kts`:
```kotlin
buildConfigField("String", "WEATHER_API_KEY", "\"1e79072404f93c5b88c1afe026dbda5d\"")
```

---

### ❌ Проблема: Город не найден

**Причина:** Название города на английском некорректно.

**Решение:**
Используйте английские названия:
- ✅ Moscow (не Москва)
- ✅ Saint Petersburg (не Санкт-Петербург)
- ✅ New York (не Нью-Йорк)

---

### ❌ Проблема: Иконки погоды не загружаются

**Причина:** Coil требует разрешение на интернет.

**Решение:**
1. Проверьте разрешения в манифесте
2. Проверьте URL: `${BuildConfig.IMG_URL}${icon}@4x.png`
3. Убедитесь что Coil добавлен в зависимости

---

### ❌ Проблема: Gradle Daemon timeout

**Причина:** Первая сборка занимает много времени.

**Решение:**
```bash
# Остановить daemon
gradlew.bat --stop

# Очистить кеш
gradlew.bat clean

# Собрать заново
gradlew.bat assembleDebug
```

---

### ❌ Проблема: "Duplicate class found"

**Причина:** Конфликт зависимостей.

**Решение:**
Уже настроено в `app/build.gradle.kts`:
```kotlin
packaging {
    resources {
        excludes += "/META-INF/{AL2.0,LGPL2.1}"
    }
}
```

---

### ❌ Проблема: Эмулятор не запускается

**Причина:** Недостаточно ресурсов или виртуализация отключена.

**Решение:**
1. Включите виртуализацию в BIOS (VT-x/AMD-V)
2. Установите Intel HAXM или Hyper-V
3. Создайте эмулятор с меньшим разрешением
4. Используйте реальное устройство

---

### ❌ Проблема: "Failed to install APK"

**Причина:** Недостаточно места или старая версия уже установлена.

**Решение:**
```bash
# Удалить старую версию
adb uninstall com.moosebro.mbw

# Установить заново
gradlew.bat installDebug
```

---

### ❌ Проблема: Медленная работа приложения

**Причина:** Debug build с логированием.

**Решение:**
Для production отключите logging в `RetrofitClient.kt`:
```kotlin
// Закомментируйте эту строку:
// .addInterceptor(loggingInterceptor)
```

---

### ❌ Проблема: "SDK location not found"

**Причина:** Android SDK не настроен.

**Решение:**
Создайте файл `local.properties`:
```properties
sdk.dir=C\:\\Users\\YOUR_USERNAME\\AppData\\Local\\Android\\Sdk
```

---

### ❌ Проблема: Ошибки Compose Preview

**Причина:** Preview не поддерживает некоторые функции.

**Решение:**
Запускайте приложение на эмуляторе/устройстве, а не в Preview.

---

## 🆘 Если ничего не помогло:

### 1. Полная очистка проекта:
```bash
gradlew.bat clean
```

### 2. Инвалидация кеша Android Studio:
```
File → Invalidate Caches → Invalidate and Restart
```

### 3. Удаление .gradle и .idea:
```bash
rmdir /s /q .gradle
rmdir /s /q .idea
```

### 4. Переоткрытие проекта:
```
File → Close Project
File → Open → Выбрать папку MBW
```

### 5. Проверка логов:
```
Build → Build Output
или
View → Tool Windows → Logcat (после запуска на устройстве)
```

---

## 📞 Полезные команды Gradle:

```bash
# Показать зависимости
gradlew.bat :app:dependencies

# Показать таски
gradlew.bat tasks

# Очистить проект
gradlew.bat clean

# Собрать Debug
gradlew.bat assembleDebug

# Собрать Release
gradlew.bat assembleRelease

# Установить на устройство
gradlew.bat installDebug

# Запустить тесты
gradlew.bat test

# Обновить зависимости
gradlew.bat build --refresh-dependencies
```

---

## ✅ Чеклист перед запуском:

- [ ] Android Studio установлена (версия Flamingo+)
- [ ] JDK 8+ установлен
- [ ] Android SDK установлен
- [ ] Эмулятор создан или устройство подключено
- [ ] Интернет доступен
- [ ] Gradle синхронизирован
- [ ] Проект собран без ошибок
- [ ] Разрешения в манифесте добавлены
- [ ] BuildConfig сгенерирован

---

## 🎯 Быстрая проверка работоспособности:

1. **Открыть:** Android Studio → Open → MBW
2. **Синхронизировать:** Gradle sync завершился успешно
3. **Собрать:** Build → Make Project (Ctrl+F9)
4. **Запустить:** Run → Run 'app' (Shift+F10)
5. **Проверить:** Приложение открылось, погода загрузилась

Если все 5 шагов прошли успешно - приложение работает! 🎉

---

**Если проблема не решена - проверьте логи в Logcat!**

