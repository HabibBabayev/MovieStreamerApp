package com.example.moviestreamerapp.screens.main

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.moviestreamerapp.general.BaseViewModel
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.model.Genre
import com.example.moviestreamerapp.repository.MovieRepository
import com.example.moviestreamerapp.stateEventControl.HomeEvent
import com.example.moviestreamerapp.stateEventControl.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val repository: MovieRepository
): BaseViewModel<HomeUiState, HomeEvent>() {
    override val initialState: HomeUiState
        get() = HomeUiState()



    override fun onEvent(event: HomeEvent) {
        when(event){
            is HomeEvent.GetPopularMovies->{
                getPopularMovies()
            }
            is HomeEvent.GetNewReleasedMovies->{
                getNewReleasedMovies()
            }
            is HomeEvent.GetTopRatedMovies->{
                getTopMovies()
            }
            is HomeEvent.GetGenres->{
                getGenres()
            }

        }
    }

    private fun getGenres(){
        viewModelScope.launch {
            repository.getMovieGenres().collect { genre->
                when(genre){
                    is Resource.Loading->{
                        updateState {state->
                            state.copy(

                            )
                        }
                    }
                    is Resource.Success->{
                        Log.e("ugurlu", genre.data.toString())
                        updateState {state->
                            state.copy(
                             genre = genre.data

                                )
                        }
                    }
                    is Resource.Error->{
                        updateState {state->
                            state.copy(


                                )
                        }
                    }
                }
            }
        }
    }
    private fun getPopularMovies(){
        viewModelScope.launch {
            repository.getPopularMovies().collect {movies->
                when(movies){
                    is Resource.Loading->{
                        updateState{
                            it.copy(
                                loading = true,
                                error = false,
                                success = false
                            )
                        }
                    }
                    is Resource.Success->{
                        updateState {
                            it.copy(
                                popularMovies = movies.data,
                                loading = false,
                                error = false,
                                success = true
                            )
                        }
                    }
                    is Resource.Error->{
                        updateState {
                            it.copy(
                                loading = false,
                                error = false,
                                success = false
                            )
                        }
                    }

                }
            }
        }
    }
    private fun getNewReleasedMovies(){
        viewModelScope.launch {
            repository.getNewMovies().collect {movies->
                when(movies){
                    is Resource.Loading->{
                        updateState{
                            it.copy(
                                loading = true,
                                error = false,
                                success = false
                            )
                        }
                    }
                    is Resource.Success->{
                        updateState {
                            it.copy(
                                newReleasedMovies = movies.data,
                                loading = false,
                                error = false,
                                success = true
                            )
                        }
                    }
                    is Resource.Error->{
                        updateState {
                            it.copy(
                                loading = false,
                                error = false,
                                success = false
                            )
                        }
                    }

                }
            }
        }
    }
    private fun getTopMovies(){
        viewModelScope.launch {
            repository.getTopMovies().collect {movies->
                when(movies){
                    is Resource.Loading->{
                        updateState{
                            it.copy(
                                loading = true,
                                error = false,
                                success = false
                            )
                        }
                    }
                    is Resource.Success->{
                        updateState {
                            it.copy(
                                topRatedMovies = movies.data,
                                loading = false,
                                error = false,
                                success = true
                            )
                        }
                    }
                    is Resource.Error->{
                        updateState {
                            it.copy(
                                loading = false,
                                error = false,
                                success = false
                            )
                        }
                    }

                }
            }
        }
    }
    init {
        onEvent(HomeEvent.GetPopularMovies)
        onEvent(HomeEvent.GetTopRatedMovies)
        onEvent(HomeEvent.GetNewReleasedMovies)
        onEvent(HomeEvent.GetGenres)


    }
}