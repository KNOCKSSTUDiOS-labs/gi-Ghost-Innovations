package Hollywoodimaging.studio.engine.persistence

import android.content.Context
import android.preference.PreferenceManager

object GIPersistence {

    private const val KEY_RELOAD_COUNT = "gi_reload_count"

    fun saveReloadCount(context: Context, count: Int) {
        PreferenceManager.getDefaultSharedPreferences(context)
            .edit()
            .putInt(KEY_RELOAD_COUNT, count)
            .apply()
    }

    fun loadReloadCount(context: Context): Int {
        return PreferenceManager.getDefaultSharedPreferences(context)
            .getInt(KEY_RELOAD_COUNT, 0)
    }
}
