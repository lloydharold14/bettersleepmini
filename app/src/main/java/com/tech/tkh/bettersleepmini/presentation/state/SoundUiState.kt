package com.tech.tkh.bettersleepmini.presentation.state

import com.tech.tkh.bettersleepmini.domain.model.Sound

data class SoundUiState(
    val sounds: List<Sound> = emptyList(),
    val isPlaying: Boolean = false,
)