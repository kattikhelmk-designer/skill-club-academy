package com.skillclubacademy.data.model

import androidx.annotation.DrawableRes

data class Course(
    val id: Int,
    val title: String,
    val ageRange: String,
    val imageUrl: String,
    @DrawableRes val placeholderRes: Int = 0
) {
    val detailUrl: String
        get() = "https://www.skillclubsportacademy.com/Course/Packages/$id"
}
