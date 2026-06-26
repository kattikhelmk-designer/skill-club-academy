package com.skillclubacademy.navigation

import android.net.Uri

object Routes {
    const val SPLASH = "splash"
    const val MAIN = "main"
    const val HOME = "home"
    const val COURSES = "courses"
    const val BRANCHES = "branches"
    const val GALLERY = "gallery"
    const val CONTACT = "contact"
    const val WEBVIEW = "webview?url={url}&title={title}"
    const val COURSE_DETAIL = "course/{courseId}"
    const val BRANCH_DETAIL = "branch/{branchId}"
    const val GALLERY_FULLSCREEN = "gallery_fullscreen?imageUrl={imageUrl}"

    fun webView(url: String, title: String): String {
        return "webview?url=${Uri.encode(url)}&title=${Uri.encode(title)}"
    }

    fun courseDetail(courseId: Int): String = "course/$courseId"

    fun branchDetail(branchId: Int): String = "branch/$branchId"

    fun galleryFullscreen(imageUrl: String): String {
        return "gallery_fullscreen?imageUrl=${Uri.encode(imageUrl)}"
    }
}
