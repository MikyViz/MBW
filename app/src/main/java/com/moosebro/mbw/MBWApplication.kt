package com.moosebro.mbw

import android.app.Application
import android.os.StrictMode

class MBWApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        if (BuildConfig.DEBUG) {
            // Включаем StrictMode для обнаружения блокирующих операций на UI-потоке
            StrictMode.setThreadPolicy(
                StrictMode.ThreadPolicy.Builder()
                    .detectAll() // Обнаруживает все нарушения: сеть, диск, кастомные слоу колы
                    .penaltyLog() // Логирует в Logcat
                    .penaltyFlashScreen() // Моргает экран при нарушении (опционально)
                    .build()
            )

            // Обнаружение утечек памяти и других VM проблем
            StrictMode.setVmPolicy(
                StrictMode.VmPolicy.Builder()
                    .detectAll()
                    .penaltyLog()
                    .build()
            )

            // Включаем отладку корутин (покажет имена корутин в стектрейсах)
            System.setProperty("kotlinx.coroutines.debug", "on")
        }
    }
}

