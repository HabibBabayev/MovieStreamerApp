package com.example.moviestreamerapp.stateEventControl

sealed class SearchEvent {
    data class OnUserQuery(val query: String): SearchEvent()
    data object Empty: SearchEvent()
}