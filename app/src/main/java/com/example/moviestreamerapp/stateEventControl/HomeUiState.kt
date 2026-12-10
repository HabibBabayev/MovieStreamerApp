package com.example.moviestreamerapp.stateEventControl

import com.example.moviestreamerapp.model.Genre
import com.example.moviestreamerapp.model.MovieDetails
import com.example.moviestreamerapp.model.MoviesDO
import com.example.moviestreamerapp.model.NewReleasedMoviesDO

data class HomeUiState(
    val popularMovies:List<MovieDetails> =emptyList(),
    val topRatedMovies:List<MovieDetails> =emptyList(),
    val newReleasedMovies: List<MovieDetails> =emptyList(),
    val genre: List<Genre> =emptyList(),
    val loading:Boolean=false,
    val error:Boolean=false,
    val success: Boolean=false,


)