package com.tech.tkh.bettersleepmini.data.local

import com.tech.tkh.bettersleepmini.R
import javax.inject.Inject

class LocalSoundData @Inject constructor() {

    fun getInitialSounds(): List<SoundEntity> = listOf(
        SoundEntity(
            id = 1,
            name = "Rain",
            imageResId = R.drawable.sound_rain_normal,
            selectedImageResId = R.drawable.sound_rain_selected,
            audioResId = R.raw.rain
        ),
        SoundEntity(
            id = 2,
            name = "Bird",
            imageResId = R.drawable.sound_birds_normal,
            selectedImageResId = R.drawable.sound_birds_selected,
            audioResId = R.raw.birds
        ),
        SoundEntity(
            id = 3,
            name = "Ocean",
            imageResId = R.drawable.sound_ocean_normal,
            selectedImageResId = R.drawable.sound_ocean_selected,
            audioResId = R.raw.ocean
        ),
        SoundEntity(
            id = 4,
            name = "Lounge",
            imageResId = R.drawable.sound_lounge_normal,
            selectedImageResId = R.drawable.sound_lounge_selected,
            audioResId = R.raw.lounge
        ),
        SoundEntity(
            id = 5,
            name = "Wind",
            imageResId = R.drawable.sound_wind_normal,
            selectedImageResId = R.drawable.sound_wind_selected,
            audioResId = R.raw.wind
        ),
        SoundEntity(
            id = 6,
            name = "Flute",
            imageResId = R.drawable.sound_flute_normal,
            selectedImageResId = R.drawable.sound_flute_selected,
            audioResId = R.raw.flute
        ),
        SoundEntity(
            id = 7,
            name = "MusicBox",
            imageResId = R.drawable.sound_musicbox_normal,
            selectedImageResId = R.drawable.sound_musicbox_selected,
            audioResId = R.raw.musicbox
        ),
        SoundEntity(
            id = 8,
            name = "Piano",
            imageResId = R.drawable.sound_piano_normal,
            selectedImageResId = R.drawable.sound_piano_selected,
            audioResId = R.raw.piano
        ),
        SoundEntity(
            id = 9,
            name = "Orchestral",
            imageResId = R.drawable.sound_orchestral_normal,
            selectedImageResId = R.drawable.sound_orchestral_selected,
            audioResId = R.raw.orchestral
        )
    )
}
