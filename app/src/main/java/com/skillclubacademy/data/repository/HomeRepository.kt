package com.skillclubacademy.data.repository

import com.skillclubacademy.data.model.AcademyStats
import com.skillclubacademy.data.model.Testimonial
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepository @Inject constructor(
    private val courseRepository: CourseRepository,
    private val branchRepository: BranchRepository
) {
    fun getStats(): AcademyStats = AcademyStats(
        instructors = 25,
        pools = 5,
        happyClients = 500
    )

    fun getTestimonials(): List<Testimonial> = listOf(
        Testimonial(
            id = 1,
            name = "Amina Siddique",
            review = "We have been with coach Imran at Skill club for more than 3 years. He is an excellent coach and my 3 kids have progressed immensely under his mentorship. All the coaches are extremely friendly and patient.",
            rating = 5
        ),
        Testimonial(
            id = 2,
            name = "Dharmaraj Ganesan",
            review = "Very good environment for the kids to learn from the basics. Coaches are really good, supportive and understanding the capabilities of the kids and enhancing their confidence.",
            rating = 5
        ),
        Testimonial(
            id = 3,
            name = "Anisha Jeelani",
            review = "My kids enjoying the classes here as they give the best training with special lady coach. Hats off to the team and wish all the best.",
            rating = 5
        )
    )

    fun getCoursesPreview() = courseRepository.getCourses().take(4)

    fun getBranchesPreview() = branchRepository.getBranches()
}
