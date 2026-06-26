package com.skillclubacademy.data.repository

import com.skillclubacademy.data.Constants
import com.skillclubacademy.data.model.Branch
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BranchRepository @Inject constructor() {

    fun getBranches(): List<Branch> = listOf(
        Branch(
            id = 1,
            name = "Star International School Al Twar 4, Dubai",
            hours = "Mon–Fri 4:10 PM – 9:00 PM | Sat–Sun 8:00 AM – 4:20 PM",
            imageUrl = "${Constants.BASE_URL}images/branches/al-twar.jpg",
            address = "Star International School Al Twar 4, Dubai, UAE",
            mapQuery = "Star International School Al Twar 4 Dubai"
        ),
        Branch(
            id = 2,
            name = "Jacobs Garden, Bur Dubai",
            hours = "Mon–Sun 5:30 PM – 10:00 PM",
            imageUrl = "${Constants.BASE_URL}images/branches/jacobs-garden.jpg",
            address = "Jacobs Garden, Bur Dubai, UAE",
            mapQuery = "Jacobs Garden Bur Dubai"
        ),
        Branch(
            id = 3,
            name = "Crystal Plaza, Sharjah",
            hours = "Mon–Sun 6:00 PM – 10:30 PM",
            imageUrl = "${Constants.BASE_URL}images/branches/crystal-plaza.jpg",
            address = "Crystal Plaza, Sharjah, UAE",
            mapQuery = "Crystal Plaza Sharjah"
        ),
        Branch(
            id = 4,
            name = "TIME Asma Hotel, Al Barsha 1, Dubai",
            hours = "Every day 4:30 PM – 9:00 PM",
            imageUrl = "${Constants.BASE_URL}images/branches/al-barsha.jpg",
            address = "TIME Asma Hotel, Al Barsha 1, Dubai, UAE",
            mapQuery = "TIME Asma Hotel Al Barsha 1 Dubai"
        ),
        Branch(
            id = 5,
            name = "Private Home Sessions",
            hours = "Flexible scheduling at your location",
            imageUrl = "${Constants.BASE_URL}images/branches/private-home.jpg",
            address = "At your doorstep — Dubai & Sharjah",
            mapQuery = "Dubai UAE"
        )
    )

    fun getBranchById(id: Int): Branch? = getBranches().find { it.id == id }
}
