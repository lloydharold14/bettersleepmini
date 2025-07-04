package com.tech.tkh.bettersleepmini.domain.usecase

import com.tech.tkh.bettersleepmini.domain.model.Sound
import com.tech.tkh.bettersleepmini.domain.repository.SoundRepository
import javax.inject.Inject

class GetSoundUseCase @Inject constructor(private val repository: SoundRepository) {

    suspend operator fun invoke(): Result<List<Sound>> {
        return try {
            val sounds = repository.getSounds()
            Result.success(sounds)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}