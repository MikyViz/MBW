package com.moosebro.mbw.util

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import java.util.Locale

object LocaleHelper {
    
    fun setLocale(context: Context, languageCode: String): Context {
        val locale = when (languageCode) {
            "ru" -> Locale("ru")
            "en" -> Locale("en")
            "he" -> Locale("he")
            "system" -> Locale.getDefault()
            else -> Locale.getDefault()
        }
        
        Locale.setDefault(locale)
        
        val config = Configuration(context.resources.configuration)
        config.setLocale(locale)
        
        return context.createConfigurationContext(config)
    }
    
    fun getLocale(languageCode: String): Locale {
        return when (languageCode) {
            "ru" -> Locale("ru")
            "en" -> Locale("en")
            "he" -> Locale("he")
            else -> Locale.getDefault()
        }
    }
}
