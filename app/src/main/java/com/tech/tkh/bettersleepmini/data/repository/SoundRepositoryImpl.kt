package com.tech.tkh.bettersleepmini.data.repository

import com.tech.tkh.bettersleepmini.data.local.LocalSoundData
import com.tech.tkh.bettersleepmini.data.local.SoundPreferencesManager
import com.tech.tkh.bettersleepmini.data.toDomain
import com.tech.tkh.bettersleepmini.domain.model.Sound
import com.tech.tkh.bettersleepmini.domain.repository.SoundRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class SoundRepositoryImpl @Inject constructor(
    private val localSoundData: LocalSoundData,
    private val soundPreferencesManager: SoundPreferencesManager
) : SoundRepository {

    private var cachedSounds: List<Sound> = emptyList()

    override suspend fun getSounds(): List<Sound> {
        val baseSounds = localSoundData.getInitialSounds().map { it.toDomain() }

        val selectedIds = soundPreferencesManager.getSelectedSoundIds().first().map { it.toInt() }.toSet()
        cachedSounds = baseSounds.map {
            it.copy(isSelected = it.id in selectedIds)
        }
        return cachedSounds
    }

    override suspend fun saveSounds(updatedSounds: List<Sound>) {
        cachedSounds = updatedSounds
        val selectedIds = updatedSounds.filter { it.isSelected }.map { it.id }.toSet()
        soundPreferencesManager.saveSelectedSoundIds(selectedIds)
    }
}