package com.example.moviestreamerapp.model


import com.google.gson.annotations.SerializedName

data class NewReleasedMoviesDO(
    @SerializedName("dates")
    val dates: Dates?,
    @SerializedName("page")
    val page: Int?,
    @SerializedName("results")
    val results: List<MovieDetails>,
    @SerializedName("total_pages")
    val totalPages: Int?,
    @SerializedName("total_results")
    val totalResults: Int?
)