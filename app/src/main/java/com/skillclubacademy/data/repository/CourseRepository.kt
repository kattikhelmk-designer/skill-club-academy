package com.skillclubacademy.data.repository

import com.skillclubacademy.data.Constants
import com.skillclubacademy.data.model.Course
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CourseRepository @Inject constructor() {

    fun getCourses(): List<Course> = listOf(
        Course(
            id = 1,
            title = "Beginner Classes",
            ageRange = "3–14 Years",
            imageUrl = "${Constants.BASE_URL}images/courses/beginner-classes.jpg"
        ),
        Course(
            id = 2,
            title = "Beginner Membership",
            ageRange = "3–14 Years",
            imageUrl = "${Constants.BASE_URL}images/courses/beginner-membership.jpg"
        ),
        Course(
            id = 3,
            title = "Adult Classes",
            ageRange = "15–60 Years",
            imageUrl = "${Constants.BASE_URL}images/courses/adult-classes.jpg"
        ),
        Course(
            id = 4,
            title = "Adult Membership",
            ageRange = "15–60 Years",
            imageUrl = "${Constants.BASE_URL}images/courses/adult-membership.jpg"
        ),
        Course(
            id = 5,
            title = "Intermediate / Senior Squad Classes",
            ageRange = "7–25 Years",
            imageUrl = "${Constants.BASE_URL}images/courses/intermediate-classes.jpg"
        ),
        Course(
            id = 6,
            title = "Intermediate / Senior Squad Membership",
            ageRange = "7–25 Years",
            imageUrl = "${Constants.BASE_URL}images/courses/intermediate-membership.jpg"
        ),
        Course(
            id = 7,
            title = "Private Home Sessions",
            ageRange = "All Ages",
            imageUrl = "${Constants.BASE_URL}images/courses/private-home.jpg"
        ),
        Course(
            id = 8,
            title = "Competitive Squad Training",
            ageRange = "7–25 Years",
            imageUrl = "${Constants.BASE_URL}images/courses/competitive-squad.jpg"
        )
    )

    fun getCourseById(id: Int): Course? = getCourses().find { it.id == id }
}
