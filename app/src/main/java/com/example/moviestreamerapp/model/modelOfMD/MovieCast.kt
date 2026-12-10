package com.example.moviestreamerapp.model.modelOfMD


import com.google.gson.annotations.SerializedName

data class MovieCast(
    @SerializedName("cast")
    val cast: List<CastDetails>,
    @SerializedName("id")
    val id: Int?
)