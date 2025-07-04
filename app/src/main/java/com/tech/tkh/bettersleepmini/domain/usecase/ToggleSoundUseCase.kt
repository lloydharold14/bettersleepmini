package com.tech.tkh.bettersleepmini.domain.usecase

import com.tech.tkh.bettersleepmini.domain.model.Sound
import com.tech.tkh.bettersleepmini.domain.repository.SoundRepository
import javax.inject.Inject

class ToggleSoundUseCase @Inject constructor(
    private val repository: SoundRepository
) {
    suspend operator fun invoke (soundToToggle: Sound, currentSounds: List<Sound>): Result<List<Sound>> {
        val updatedSounds = currentSounds.map {
            if (it.id == soundToToggle.id) {
                it.copy(isSelected = !it.isSelected)
            } else {
                it
            }
        }

        val selectedCount = updatedSounds.count { it.isSelected }

        return if (selectedCount > 3) {
            Result.failure(Exception("Maximum 3 sounds can be selected"))
        } else {
            repository.saveSounds(updatedSounds)
            Result.success(updatedSounds)
        }
    }
}
