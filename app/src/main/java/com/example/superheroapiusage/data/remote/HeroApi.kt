package com.example.superheroapiusage.data.remote

import com.example.superheroapiusage.data.model.APIResponce
import com.example.superheroapiusage.data.model.Hero
import retrofit2.http.GET
import retrofit2.http.Path

interface HeroApi {
    @GET("api/671111a470d2d5d3b9f423ace113b95c/search/{query}")
    suspend fun searchHeroes(
        @Path("query") query: String
    ): APIResponce

    @GET("api/671111a470d2d5d3b9f423ace113b95c/{id}")
    suspend fun getHeroById(
        @Path("id") id: String
    ): Hero

    companion object {
        const val BASE_URL = "https://superheroapi.com/"
    }
}
