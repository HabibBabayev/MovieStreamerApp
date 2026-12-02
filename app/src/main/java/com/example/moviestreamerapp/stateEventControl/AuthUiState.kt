package com.example.moviestreamerapp.stateEventControl

data class AuthUiState(
    val userUid: String="",
    val email: String="",
    val password: String="",
    val isSignedUp: Boolean=false,
    val isLoggedIn: Boolean=false,
    val error: Boolean=false,
    val loading: Boolean=false,
    val errorMessage: String=""
)