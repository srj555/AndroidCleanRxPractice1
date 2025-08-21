package com.bridge.app

import android.app.Application
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

private val Application.appDataStore by preferencesDataStore(name = "bridge_prefs")

class BridgeApplication : Application() {
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        // Seed prompts on first run
        applicationScope.launch {
            val seededKey = booleanPreferencesKey("prompts_seeded")
            val prefs = appDataStore.data
            var alreadySeeded = false
            prefs.collect { values ->
                alreadySeeded = values[seededKey] == true
                this.cancel()
            }
            if (!alreadySeeded) {
                try {
                    val repository = AppGraph.provideRepository(this@BridgeApplication)
                    repository.seedPromptsIfNeeded()
                } catch (_: Throwable) {
                }
                appDataStore.edit { it[seededKey] = true }
            }
        }
    }
}
