package com.tech.tkh.bettersleepmini.presentation.state

import com.tech.tkh.bettersleepmini.domain.model.Sound

sealed class SoundIntent {
    data class ToggleSound(val sound: Sound) : SoundIntent()
    object PlayPauseAll : SoundIntent()
    object Clear : SoundIntent()
}