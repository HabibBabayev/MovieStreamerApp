package com.example.moviestreamerapp.stateEventControl

sealed class ReviewEvent {
    data class GetMovieReviews(val id:Int): ReviewEvent()
}