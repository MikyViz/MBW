# Публикация в Google Play Store

## 1. Подготовка Release сборки

### Шаг 1: Создание ключа подписи (keystore)

**Важно:** Храните keystore в безопасном месте! Если потеряете — не сможете обновлять приложение!

```cmd
keytool -genkey -v -keystore mbw-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias mbw-key
```

При запросе введите:
- **Пароль keystore:** (придумайте надёжный пароль)
- **Имя и фамилия:** Your Name
- **Организация:** MooseBro
- **Город:** Moscow
- **Регион:** Moscow
- **Код страны:** RU

### Шаг 2: Настройка signing config

Создайте файл `keystore.properties` в корне проекта:
```properties
storePassword=ВАШ_ПАРОЛЬ
keyPassword=ВАШ_ПАРОЛЬ
keyAlias=mbw-key
storeFile=mbw-release-key.jks
```

**⚠️ Добавьте в `.gitignore`:**
```
keystore.properties
*.jks
*.keystore
```

### Шаг 3: Обновите `app/build.gradle.kts`

Добавьте перед `android {`:
```kotlin
// Загрузка конфигурации подписи
val keystorePropertiesFile = rootProject.file("keystore.properties")
val keystoreProperties = Properties()
if (keystorePropertiesFile.exists()) {
    keystoreProperties.load(FileInputStream(keystorePropertiesFile))
}
```

В блок `android {}` добавьте:
```kotlin
signingConfigs {
    create("release") {
        keyAlias = keystoreProperties["keyAlias"] as String
        keyPassword = keystoreProperties["keyPassword"] as String
        storeFile = file(keystoreProperties["storeFile"] as String)
        storePassword = keystoreProperties["storePassword"] as String
    }
}

buildTypes {
    release {
        isMinifyEnabled = true
        isShrinkResources = true
        proguardFiles(
            getDefaultProguardFile("proguard-android-optimize.txt"),
            "proguard-rules.pro"
        )
        signingConfig = signingConfigs.getByName("release")
    }
}
```

### Шаг 4: Обновите версию приложения

В `app/build.gradle.kts` измените:
```kotlin
versionCode = 1
versionName = "1.0.0"
```

### Шаг 5: Соберите release APK/AAB

**Для Google Play (рекомендуется AAB):**
```cmd
.\gradlew bundleRelease
```

**Или APK:**
```cmd
.\gradlew assembleRelease
```

Файл будет в:
- AAB: `app\build\outputs\bundle\release\app-release.aab`
- APK: `app\build\outputs\apk\release\app-release.apk`

---

## 2. Регистрация в Google Play Console

### Шаг 1: Создайте аккаунт разработчика
1. Перейдите на https://play.google.com/console
2. Оплатите регистрацию ($25 один раз)
3. Заполните профиль разработчика

### Шаг 2: Создайте приложение
1. Нажмите **Create app**
2. Заполните:
   - **App name:** MBW Weather (или другое)
   - **Default language:** Russian
   - **App or game:** App
   - **Free or paid:** Free
3. Примите условия

### Шаг 3: Заполните обязательные разделы

#### 3.1. App content (Контент приложения)
- **Privacy policy:** Нужно создать! (см. ниже шаблон)
- **App access:** All functionality is available without restrictions
- **Ads:** Does not contain ads (если нет рекламы)
- **Content ratings:** Заполните анкету (обычно 3+)
- **Target audience:** 3+ (для погоды)
- **News app:** No

#### 3.2. Store listing (Описание в Store)
- **App name:** MBW Weather
- **Short description:** Простое и красивое приложение прогноза погоды
- **Full description:** 
```
Приложение для просмотра текущей погоды в любом городе мира.

Возможности:
• Актуальная информация о погоде
• Поиск по городам
• Температура, влажность, давление, ветер
• Время восхода и заката
• Красивый современный интерфейс

Данные от OpenWeatherMap API
```

- **App icon:** 512x512 PNG (создайте из вашей иконки)
- **Feature graphic:** 1024x500 PNG (создайте баннер)
- **Screenshots:** Минимум 2 скриншота (телефон 16:9 или 9:16)
  - Сделайте скриншоты экрана погоды
  - Размер: минимум 320px, максимум 3840px

#### 3.3. Main store listing (Графика)
Загрузите:
- **App icon** (512x512)
- **Feature graphic** (1024x500)
- **Phone screenshots** (минимум 2)

### Шаг 4: Загрузите AAB
1. Перейдите в **Release → Production**
2. Нажмите **Create new release**
3. Загрузите `app-release.aab`
4. Укажите **Release name:** 1.0.0
5. Напишите **Release notes:**
```
Первый релиз приложения MBW Weather:
• Просмотр текущей погоды
• Поиск по городам
• Подробная информация о погоде
```

### Шаг 5: Отправьте на проверку
1. Заполните все обязательные разделы (будут помечены красным)
2. Нажмите **Send for review**
3. Ожидайте 1-3 дня проверки

---

## 3. Политика конфиденциальности (Privacy Policy)

Создайте HTML-файл и разместите на GitHub Pages или hosting:

```html
<!DOCTYPE html>
<html>
<head>
    <title>MBW Weather - Privacy Policy</title>
</head>
<body>
    <h1>Privacy Policy for MBW Weather</h1>
    <p>Last updated: November 11, 2025</p>
    
    <h2>Data Collection</h2>
    <p>MBW Weather does not collect, store, or share any personal data.</p>
    
    <h2>Weather Data</h2>
    <p>Weather data is provided by OpenWeatherMap API. Search queries are sent to their servers to retrieve weather information.</p>
    
    <h2>Internet Permission</h2>
    <p>The app requires internet permission to fetch weather data from OpenWeatherMap API.</p>
    
    <h2>Contact</h2>
    <p>If you have any questions, contact us at: your-email@example.com</p>
</body>
</html>
```

Разместите на GitHub Pages:
1. Создайте репозиторий `mbw-privacy`
2. Загрузите `index.html`
3. В Settings → Pages → включите GitHub Pages
4. Используйте ссылку вида: `https://yourusername.github.io/mbw-privacy/`

---

## 4. Чеклист перед публикацией

- [ ] Удалён весь debug код
- [ ] Проверено на разных устройствах/эмуляторах
- [ ] Нет крашей и ANR
- [ ] API ключ OpenWeatherMap работает
- [ ] Создан keystore (сохранён в безопасном месте!)
- [ ] Собран release AAB
- [ ] Создана политика конфиденциальности
- [ ] Подготовлены скриншоты (минимум 2)
- [ ] Создана иконка 512x512
- [ ] Создан feature graphic 1024x500
- [ ] Заполнены все обязательные поля в Play Console
- [ ] Указан правильный email для связи

---

## 5. После публикации

### Обновление приложения
Каждый раз при обновлении:
1. Увеличьте `versionCode` и `versionName` в `build.gradle.kts`
2. Соберите новый AAB: `.\gradlew bundleRelease`
3. Загрузите в Play Console → Production → Create new release
4. Опишите изменения в Release notes

### Мониторинг
- Проверяйте отзывы пользователей
- Следите за краш-репортами в Play Console → Quality → Android vitals
- Реагируйте на баги

---

## Полезные ссылки
- [Google Play Console](https://play.google.com/console)
- [Android App Bundle документация](https://developer.android.com/guide/app-bundle)
- [Требования к графике](https://support.google.com/googleplay/android-developer/answer/9866151)
- [Подписание приложения](https://developer.android.com/studio/publish/app-signing)

