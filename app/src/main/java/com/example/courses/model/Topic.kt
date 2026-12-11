package com.example.courses.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/** Un tema del catálogo: nombre, cantidad de cursos e imagen. */
data class Topic(
    @StringRes val name: Int,
    val availableCourses: Int,
    @DrawableRes val imageRes: Int
)
