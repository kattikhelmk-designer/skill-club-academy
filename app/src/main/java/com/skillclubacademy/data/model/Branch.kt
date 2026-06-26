package com.skillclubacademy.data.model

data class Branch(
    val id: Int,
    val name: String,
    val hours: String,
    val imageUrl: String,
    val address: String,
    val mapQuery: String
) {
    val detailUrl: String
        get() = "https://www.skillclubsportacademy.com/Branch/$id"
}
