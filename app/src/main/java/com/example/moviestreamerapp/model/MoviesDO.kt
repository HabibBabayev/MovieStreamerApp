package com.example.moviestreamerapp.model


import com.google.gson.annotations.SerializedName

data class MoviesDO(
    @SerializedName("page")
    val page: Int?,
    @SerializedName("results")
    val movieList: List<MovieDetails>,
    @SerializedName("total_pages")
    val totalPages: Int?,
    @SerializedName("total_results")
    val totalResults: Int?
)