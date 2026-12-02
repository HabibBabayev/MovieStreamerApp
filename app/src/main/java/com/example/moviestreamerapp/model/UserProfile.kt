package com.example.moviestreamerapp.model

data class UserProfile(
    val userUid: String="",
val fullName: String="",
val nickName: String="",
val email: String="",
val phone: String="",
val gender: String=""
)
enum class Genders{
    Man,Woman
}
