package com.example.moviestreamerapp.stateEventControl

import com.example.moviestreamerapp.model.Genders

data class ProfileUiState (
    val userUid: String="",
    val fullName: String="",
    val nickName: String="",
    val email: String="",
    val phone: String="",
    val gender: String="",
    val isSuccessful: Boolean=false,
    val error: Boolean=false,
    val errorMessage: String="",
    val loading: Boolean=false
)