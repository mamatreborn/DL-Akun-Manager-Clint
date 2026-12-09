package com.jhaiian.clint.app

import android.app.Application
import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.preference.PreferenceManager
import com.jhaiian.clint.browser.network.NetworkSwitchMonitor
import com.jhaiian.clint.downloads.ClintDownloadManager
import com.jhaiian.clint.privacy.PrivacyGuard
import com.jhaiian.clint.quiver.QuiverGuardAutoUpdater
import com.jhaiian.clint.settings.datasaver.DataSaverMode
import com.jhaiian.clint.ui.theme.SystemDarkState
import com.jhaiian.clint.util.loadMeasurementSystemPreference
import java.util.concurrent.atomic.AtomicBoolean

// v0.6.7-ID-clintlib: titik masuk Clint saat dipakai sebagai LIBRARY di
// dalam DL Akun Manager. DL punya Application sendiri (Tauri), jadi
// ClintApplication.onCreate tidak pernah jalan — init yang sama dijalankan
// manual dari sini, satu kali, sebelum activity Clint pertama dibuka.
// Yang sengaja TIDAK diikutkan: pelacakan activity (currentActivity) dari
// ClintApplication, karena tidak ada kode Clint lain yang memakainya.
object ClintLibrary {

    private val initialized = AtomicBoolean(false)

    @JvmStatic
    fun init(context: Context) {
        if (!initialized.compareAndSet(false, true)) return
        val app = context.applicationContext as Application
        applyNightMode(app)
        SystemDarkState.install(app)
        loadMeasurementSystemPreference(app)
        DataSaverMode.register(app)
        NetworkSwitchMonitor.register(app)
        PrivacyGuard.install(app)
        ClintDownloadManager.init(app)
        QuiverGuardAutoUpdater.schedule(app)
    }

    // Salinan ClintApplication.applyNightMode (baca tema dari prefs Clint).
    private fun applyNightMode(context: Context) {
        val prefs = PreferenceManager.getDefaultSharedPreferences(context)
        val theme = prefs.getString("app_theme", "system") ?: "system"
        AppCompatDelegate.setDefaultNightMode(
            when (theme) {
                "dark" -> AppCompatDelegate.MODE_NIGHT_YES
                "light" -> AppCompatDelegate.MODE_NIGHT_NO
                else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            }
        )
    }
}
