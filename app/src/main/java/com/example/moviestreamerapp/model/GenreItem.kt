package com.example.moviestreamerapp.model


import com.google.gson.annotations.SerializedName

data class GenreItem(
    @SerializedName("genres")
    val genres: List<Genre>
)