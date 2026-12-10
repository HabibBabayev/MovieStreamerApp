package com.example.moviestreamerapp.stateEventControl

import com.example.moviestreamerapp.navigation.NavRoutes

sealed class SingleMovieEvent {
    data class GetMovieDetails(val id:Int): SingleMovieEvent()
    data class GetMovieCast(val id:Int): SingleMovieEvent()


}