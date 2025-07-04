package com.tech.tkh.bettersleepmini.data.local

data class SoundEntity(
    val id: Int,
    val name: String,
    val imageResId: Int,
    val selectedImageResId: Int,
    val audioResId: Int,
    val isSelected: Boolean = false
)
