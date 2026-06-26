package com.skillclubacademy.data.model

data class Testimonial(
    val id: Int,
    val name: String,
    val review: String,
    val rating: Int = 5
)
