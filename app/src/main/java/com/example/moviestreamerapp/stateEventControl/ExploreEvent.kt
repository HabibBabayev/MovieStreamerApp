package com.example.moviestreamerapp.stateEventControl

sealed class ExploreEvent {
    data object GetAllMovies: ExploreEvent()
    data object GetGenres: ExploreEvent()
    data class Error(val message: String): ExploreEvent()
}