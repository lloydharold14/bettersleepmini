package com.tech.tkh.bettersleepmini.presentation.player

import android.content.Context
import android.media.MediaPlayer
import com.tech.tkh.bettersleepmini.domain.model.Sound
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AudioPlayerManager @Inject constructor(@ApplicationContext private val context: Context) {

    private val players = mutableMapOf<Int, MediaPlayer>()

    fun playSingleSound(sound: Sound) {
        if (players.containsKey(sound.id)) return

        val player = MediaPlayer.create(context, sound.audioResId).apply {
            isLooping = true
            start()
        }
        players[sound.id] = player
    }

    fun stopSound(sound: Sound) {
        players[sound.id]?.apply {
            stop()
            release()
        }
        players.remove(sound.id)
    }

    fun pauseAll() {
        players.values.forEach { it.pause() }
    }

    fun resumeAll() {
        players.values.forEach { it.start() }
    }

    fun stopAll() {
        players.values.forEach {
            it.stop()
            it.release()
        }
        players.clear()
    }
}
