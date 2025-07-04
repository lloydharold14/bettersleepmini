package com.tech.tkh.bettersleepmini.domain.repository

import com.tech.tkh.bettersleepmini.domain.model.Sound

interface SoundRepository {
   suspend fun getSounds(): List<Sound>
   suspend fun saveSounds(updatedSounds: List<Sound>)
}