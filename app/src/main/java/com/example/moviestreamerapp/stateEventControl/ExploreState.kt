package com.example.moviestreamerapp.stateEventControl

import com.example.moviestreamerapp.model.Genre
import com.example.moviestreamerapp.model.MovieDetails

data class ExploreState(
    val movies:List<MovieDetails> =emptyList(),
    val success: Boolean=false,
    val loading: Boolean=false,
    val errorMessage: String="",
    val genre: List<Genre> =emptyList()
)
