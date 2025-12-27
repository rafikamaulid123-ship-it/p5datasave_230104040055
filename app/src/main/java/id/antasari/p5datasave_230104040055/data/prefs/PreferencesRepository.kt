package id.antasari.p5datasave_230104040055.data.prefs

import android.content.Context
import android.content.SharedPreferences

class PreferencesRepository(context: Context) {
    private val prefs: SharedPreferences = 
        context.getSharedPreferences("keva_prefs", Context.MODE_PRIVATE)
    
    companion object {
        private const val KEY_NAME = "name"
        private const val KEY_NIM = "nim"
        private const val KEY_REMEMBER = "remember"
        private const val KEY_DARK = "dark"
    }
    
    fun save(data: Prefs) {
        prefs.edit().apply {
            putString(KEY_NAME, data.name)
            putString(KEY_NIM, data.nim)
            putBoolean(KEY_REMEMBER, data.remember)
            putBoolean(KEY_DARK, data.dark)
            apply()
        }
    }
    
    fun load(): Prefs {
        return Prefs(
            name = prefs.getString(KEY_NAME, "") ?: "",
            nim = prefs.getString(KEY_NIM, "") ?: "",
            remember = prefs.getBoolean(KEY_REMEMBER, false),
            dark = prefs.getBoolean(KEY_DARK, false)
        )
    }
    
    fun clear() {
        prefs.edit().apply {
            remove(KEY_NAME)
            remove(KEY_NIM)
            remove(KEY_REMEMBER)
            // Keep dark mode preference
            apply()
        }
    }
    
    fun saveDarkMode(isDark: Boolean) {
        prefs.edit().putBoolean(KEY_DARK, isDark).apply()
    }
    
    fun loadDarkMode(): Boolean {
        return prefs.getBoolean(KEY_DARK, false)
    }
}
