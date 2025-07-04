package com.tech.tkh.bettersleepmini.data

import com.tech.tkh.bettersleepmini.data.local.SoundEntity
import com.tech.tkh.bettersleepmini.domain.model.Sound

fun SoundEntity.toDomain(): Sound = Sound(
    id = id,
    name = name,
    imageResId = imageResId,
    selectedImageResId = selectedImageResId,
    audioResId = audioResId,
    isSelected = isSelected
)