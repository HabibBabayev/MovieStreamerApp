package com.example.moviestreamerapp.stateEventControl

sealed class HomeEvent {
    data object GetPopularMovies: HomeEvent()
    data object GetNewReleasedMovies: HomeEvent()
    data object GetTopRatedMovies: HomeEvent()
    data object GetGenres: HomeEvent()


}