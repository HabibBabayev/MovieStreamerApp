package com.example.moviestreamerapp.screens.auth

import androidx.lifecycle.viewModelScope
import com.example.moviestreamerapp.general.BaseViewModel
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.model.UserProfile
import com.example.moviestreamerapp.repository.AppRepository
import com.example.moviestreamerapp.stateEventControl.AuthEvent
import com.example.moviestreamerapp.stateEventControl.ProfileEvents
import com.example.moviestreamerapp.stateEventControl.ProfileUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    val repository: AppRepository
): BaseViewModel<ProfileUiState, ProfileEvents>() {

    override val initialState: ProfileUiState
        get() = ProfileUiState()

    override fun onEvent(event: ProfileEvents) {
        when(event){
            is ProfileEvents.onNameChange->{
                updateState {
                    it.copy(
                        fullName = event.name
                    )
                }
            }
            is ProfileEvents.onEmailChange->{
                updateState {
                    it.copy(
                        email = event.email
                    )
                }
            }
            is ProfileEvents.onPhoneChange->{
                updateState {
                    it.copy(
                        phone = event.phone
                    )
                }
            }
            is ProfileEvents.onGenderChange->{
                updateState {
                    it.copy(
                        gender = event.gender
                    )
                }
            }
            is ProfileEvents.onNickNameChange->{
                updateState {
                    it.copy(
                        nickName = event.nickname
                    )
                }
            }
            is ProfileEvents.onCreateProfile->{
                createProfile()
            }
        }
    }
    private fun createProfile(){
        val state=getUiState()
        viewModelScope.launch {
            repository.createProfile(
                UserProfile(state.userUid, state.fullName,state.nickName,state.email,state.phone,state.gender)
            ).collect {response->
                when(response){
                    is Resource.Loading->{
                        updateState {
                            it.copy(
                                loading = true,
                                error = false,
                                isSuccessful = false,
                            )
                        }
                    }
                    is Resource.Success->{
                        updateState {
                            it.copy(
                                loading = false,
                                error = false,
                                isSuccessful = true,

                            )
                        }
                    }
                    is Resource.Error->{
                        updateState {
                            it.copy(
                                error = true,
                                errorMessage = response.message,
                                loading = false,
                                isSuccessful = false
                            )
                        }
                    }
                }
            }
        }
    }
}