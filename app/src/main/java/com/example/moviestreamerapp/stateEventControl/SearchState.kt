package com.example.moviestreamerapp.stateEventControl

import com.example.moviestreamerapp.model.MovieDetails

interface SearchState {
    object Empty: SearchState
    object Searching: SearchState
    data class SearchContent(val query:String,
        val result:List<MovieDetails>): SearchState
    data class Error(val message: String): SearchState
}