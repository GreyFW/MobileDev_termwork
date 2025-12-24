package com.example.superheroapiusage.data.model

import com.google.gson.annotations.SerializedName

data class APIResponce(
    val response: String,
    @SerializedName("results-for")
    val resultsFor: String,
    val results: List<Hero>?
)