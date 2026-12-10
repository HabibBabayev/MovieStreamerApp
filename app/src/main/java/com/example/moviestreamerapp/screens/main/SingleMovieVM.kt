package com.example.moviestreamerapp.screens.main

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.moviestreamerapp.general.BaseViewModel
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.navigation.NavRoutes
import com.example.moviestreamerapp.repository.MovieRepository
import com.example.moviestreamerapp.stateEventControl.SingleMovieEvent
import com.example.moviestreamerapp.stateEventControl.SingleMovieUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SingleMovieVM @Inject constructor(
    val repository: MovieRepository
): BaseViewModel<SingleMovieUiState, SingleMovieEvent>() {
    override val initialState: SingleMovieUiState
        get() = SingleMovieUiState()

    override fun onEvent(event: SingleMovieEvent) {
        when(event){
           is SingleMovieEvent.GetMovieDetails->{
               getMovieDetails(event.id)
            }
            is SingleMovieEvent.GetMovieCast->{
                getMovieCast(event.id)
            }

        }
    }
    private fun getMovieCast(id: Int){
        viewModelScope.launch {
            repository.provideMovieCast(id).collect { response->
                when(response){
                    is Resource.Loading->{
                        updateState {
                            it.copy(

                            )
                        }
                    }
                    is Resource.Success->{
                        updateState {

                            it.copy(
                                cast = response.data

                            )
                        }
                    }
                    is Resource.Error->{
                        updateState {
                            it.copy(


                            )
                        }
                    }
                }
            }
        }
    }
    private fun getMovieDetails(id: Int){
        viewModelScope.launch {
            repository.getSingleMovie(id).collect { response->
                when(response){
                    is Resource.Loading->{
                        updateState {
                            it.copy(
                                loading = true,
                                error = false,
                            )
                        }
                    }
                    is Resource.Success->{
                            updateState {
                                it.copy(
                                    movie = response.data,
                                    error = false,
                                    loading = false
                                )
                            }
                        }
                    is Resource.Error->{
                                updateState {
                                    it.copy(
                                        error = true,
                                        loading = false
                                    )
                                }
                            }
                }
            }
        }
    }


}