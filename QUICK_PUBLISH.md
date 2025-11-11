# 🚀 Быстрый старт для публикации в Google Play

## Часть 1: Подготовка ключа подписи (5 минут)

### 1. Создайте keystore
Откройте терминал в корне проекта:
```cmd
keytool -genkey -v -keystore mbw-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias mbw-key
```

**Введите данные:**
- Пароль keystore: **придумайте и ЗАПИШИТЕ!**
- Имя и фамилия: `Your Name`
- Организация: `MooseBro`
- Город: `Moscow`
- Регион: `Moscow`
- Код страны: `RU`

⚠️ **ВАЖНО:** Сохраните пароль в безопасном месте! Без него не сможете обновлять приложение!

### 2. Создайте keystore.properties
Скопируйте шаблон:
```cmd
copy keystore.properties.template keystore.properties
```

Откройте `keystore.properties` и замените:
```properties
storePassword=ВАШ_ПАРОЛЬ_ЗДЕСЬ
keyPassword=ВАШ_ПАРОЛЬ_ЗДЕСЬ
keyAlias=mbw-key
storeFile=mbw-release-key.jks
```

### 3. Соберите AAB
```cmd
.\gradlew bundleRelease
```

✅ Файл готов: `app\build\outputs\bundle\release\app-release.aab`

---

## Часть 2: Регистрация в Google Play (20 минут)

### 1. Создайте аккаунт разработчика
1. Перейдите: https://play.google.com/console
2. Оплатите $25 (один раз, навсегда)
3. Заполните профиль разработчика

### 2. Создайте приложение
1. Нажмите **Create app**
2. Заполните:
   - App name: `MBW Weather`
   - Language: `Russian`
   - Free or paid: `Free`
3. Примите условия

### 3. Минимальные требования для публикации

#### 📝 Store Listing
**Где:** Dashboard → Store presence → Main store listing

Заполните:
- **Short description:** `Простое и красивое приложение прогноза погоды`
- **Full description:**
```
Приложение для просмотра текущей погоды в любом городе мира.

Возможности:
• Актуальная информация о погоде
• Поиск по городам России и мира
• Температура, влажность, давление, ветер
• Время восхода и заката
• Красивый современный интерфейс

Данные от OpenWeatherMap API
```

#### 🎨 Графика (обязательно!)
**Минимум для публикации:**

1. **App icon** (512x512 PNG):
   - Используйте иконку из `app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp`
   - Конвертируйте в PNG и увеличьте до 512x512

2. **Feature graphic** (1024x500 PNG):
   - Создайте в Canva/Figma/Photoshop
   - Градиент синий + название "MBW Weather"

3. **Screenshots** (минимум 2):
   - Сделайте скриншоты из эмулятора
   - Минимум 320px, максимум 3840px
   - Рекомендую: главный экран + экран с погодой

#### 🔐 Privacy Policy
**Где:** Policy → App content → Privacy policy

Создайте HTML файл:
```html
<!DOCTYPE html>
<html>
<head><title>MBW Weather Privacy Policy</title></head>
<body>
    <h1>Privacy Policy</h1>
    <p>Last updated: November 11, 2025</p>
    <h2>Data Collection</h2>
    <p>MBW Weather does not collect, store, or share any personal data.</p>
    <h2>Weather Data</h2>
    <p>Weather data is provided by OpenWeatherMap API.</p>
    <h2>Contact</h2>
    <p>Email: your-email@example.com</p>
</body>
</html>
```

**Разместите на:**
- GitHub Pages (бесплатно)
- Или любой хостинг

#### 📱 App Content
**Где:** Policy → App content

Заполните:
- **Privacy policy:** URL вашей политики
- **Ads:** Does not contain ads
- **App access:** All functionality available
- **Content rating:** Заполните анкету (3+)
- **Target audience:** 3+
- **News app:** No

#### 📦 Countries
**Где:** Release → Production → Countries/regions

Выберите страны (рекомендую начать с России):
- ✅ Russia
- Можно добавить больше стран

---

## Часть 3: Загрузка и публикация (10 минут)

### 1. Загрузите AAB
1. Перейдите: **Release → Production**
2. Нажмите **Create new release**
3. Загрузите `app-release.aab`
4. Release name: `1.0.0`
5. Release notes:
```
Первый релиз MBW Weather:
• Просмотр текущей погоды
• Поиск по городам
• Подробная информация о погоде
```

### 2. Проверьте все разделы
В Dashboard проверьте, что все пункты зелёные:
- ✅ Store listing
- ✅ Privacy policy
- ✅ Content rating
- ✅ Target audience
- ✅ App access
- ✅ Ads declaration

### 3. Отправьте на проверку
1. Нажмите **Send for review**
2. Ожидайте 1-7 дней
3. Проверяйте email для уведомлений

---

## ✅ Чеклист перед отправкой

- [ ] AAB собран и подписан
- [ ] Keystore сохранён в безопасном месте
- [ ] Privacy Policy размещена
- [ ] Загружены иконка 512x512
- [ ] Загружен feature graphic 1024x500
- [ ] Загружены минимум 2 скриншота
- [ ] Заполнено описание приложения
- [ ] Выбрана возрастная категория (3+)
- [ ] Указано "Does not contain ads"
- [ ] Выбраны страны публикации
- [ ] Все разделы в Dashboard зелёные

---

## 🆘 Частые проблемы

### ❌ "Keystore not found"
**Решение:** Проверьте путь в `keystore.properties`, файл должен быть в корне проекта.

### ❌ "Privacy Policy required"
**Решение:** Разместите HTML на GitHub Pages и укажите ссылку.

### ❌ "Graphics required"
**Решение:** Загрузите минимум: icon 512x512, feature graphic 1024x500, 2 скриншота.

### ❌ "Content rating required"
**Решение:** Заполните анкету в App content → Content rating.

---

## 📞 Контакты

Если возникли вопросы:
1. Проверьте [PUBLISH_GUIDE.md](PUBLISH_GUIDE.md) — полная инструкция
2. Google Play Help: https://support.google.com/googleplay/android-developer
3. Документация Android: https://developer.android.com/studio/publish

---

## 🎉 После публикации

### Обновление приложения
1. В `app/build.gradle.kts` увеличьте:
   ```kotlin
   versionCode = 2  // было 1
   versionName = "1.0.1"  // было "1.0.0"
   ```
2. Соберите новый AAB: `.\gradlew bundleRelease`
3. Загрузите в Play Console → Production → Create new release
4. Опишите изменения

### Мониторинг
- **Отзывы:** Play Console → Quality → Reviews
- **Крашы:** Play Console → Quality → Android vitals
- **Статистика:** Play Console → Statistics

---

**Удачи с публикацией! 🚀**

