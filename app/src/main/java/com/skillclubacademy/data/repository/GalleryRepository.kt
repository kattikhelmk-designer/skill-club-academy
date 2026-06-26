package com.skillclubacademy.data.repository

import com.skillclubacademy.data.Constants
import com.skillclubacademy.data.remote.GalleryParser
import com.skillclubacademy.data.remote.SkillClubApi
import com.skillclubacademy.util.NetworkMonitor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GalleryRepository @Inject constructor(
    private val api: SkillClubApi,
    private val parser: GalleryParser,
    private val networkMonitor: NetworkMonitor
) {
    suspend fun fetchGalleryImages(): Result<List<String>> = withContext(Dispatchers.IO) {
        if (!networkMonitor.isOnline()) {
            return@withContext Result.failure(NoInternetException())
        }
        try {
            val response = api.fetchHtml(Constants.GALLERY_URL)
            if (!response.isSuccessful) {
                return@withContext Result.failure(Exception("Failed to load gallery (${response.code()})"))
            }
            val html = response.body().orEmpty()
            val images = parser.parseImageUrls(html)
            if (images.isEmpty()) {
                Result.success(fallbackImages())
            } else {
                Result.success(images)
            }
        } catch (e: Exception) {
            if (e is NoInternetException) Result.failure(e)
            else Result.failure(e)
        }
    }

    private fun fallbackImages(): List<String> = listOf(
        "${Constants.BASE_URL}images/gallery/gallery-1.jpg",
        "${Constants.BASE_URL}images/gallery/gallery-2.jpg",
        "${Constants.BASE_URL}images/gallery/gallery-3.jpg",
        "${Constants.BASE_URL}images/gallery/gallery-4.jpg",
        "${Constants.BASE_URL}images/gallery/gallery-5.jpg",
        "${Constants.BASE_URL}images/gallery/gallery-6.jpg"
    )
}

class NoInternetException : Exception("No internet connection")
