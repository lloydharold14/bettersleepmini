package com.tech.tkh.bettersleepmini.domain.usecase

import com.tech.tkh.bettersleepmini.domain.model.Sound
import com.tech.tkh.bettersleepmini.domain.repository.SoundRepository
import javax.inject.Inject

class ClearSoundUseCase @Inject constructor(private val repository: SoundRepository) {

    suspend operator fun invoke(sounds: List<Sound>) {
        repository.saveSounds(sounds)
    }

}