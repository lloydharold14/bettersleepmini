package com.tech.tkh.bettersleepmini.domain.model

data class Sound(
    val id: Int,
    val name: String,
    val imageResId: Int,
    val selectedImageResId: Int,
    val audioResId: Int,
    val isSelected: Boolean = false
)