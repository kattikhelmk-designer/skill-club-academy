package com.skillclubacademy.data.remote

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Url

interface SkillClubApi {
    @GET
    suspend fun fetchHtml(@Url url: String): Response<String>
}
