package com.tech.tkh.bettersleepmini.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(name = "sound_preferences")

class SoundPreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context){

    companion object {
        val SELECTED_IDS = stringSetPreferencesKey("selected_sound_ids")
    }

    fun getSelectedSoundIds(): Flow<Set<String>> {
        return context.dataStore.data.map { prefs ->
            prefs[SELECTED_IDS] ?: emptySet()
        }
    }

    suspend fun saveSelectedSoundIds(ids: Set<Int>) {
        context.dataStore.edit { prefs ->
            prefs[SELECTED_IDS] = ids.map { it.toString() }.toSet()
        }
    }
}