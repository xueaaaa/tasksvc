package com.xueaaaa.tasksvc

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat


object LocaleManager {

    fun apply(lang: String) {
        val locales = if (lang == "system") {
            LocaleListCompat.getEmptyLocaleList()
        } else {
            LocaleListCompat.forLanguageTags(lang)
        }

        AppCompatDelegate.setApplicationLocales(locales)
    }
}