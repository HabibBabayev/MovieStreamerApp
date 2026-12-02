package com.example.moviestreamerapp.stateEventControl

import com.example.moviestreamerapp.model.Genders

sealed class ProfileEvents {
    data class onEmailChange(val email: String): ProfileEvents()
    data class onNameChange(val name: String): ProfileEvents()
    data class onNickNameChange(val nickname: String): ProfileEvents()
    data class onGenderChange(val gender: String): ProfileEvents()
    data class onPhoneChange(val phone: String): ProfileEvents()
    data object onCreateProfile: ProfileEvents()
}