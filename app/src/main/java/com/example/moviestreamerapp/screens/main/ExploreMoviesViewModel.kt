package com.example.moviestreamerapp.screens.main

import androidx.lifecycle.viewModelScope
import com.example.moviestreamerapp.general.BaseViewModel
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.repository.MovieRepository
import com.example.moviestreamerapp.stateEventControl.ExploreEvent
import com.example.moviestreamerapp.stateEventControl.ExploreState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class ExploreMoviesViewModel @Inject constructor(
    val repository: MovieRepository
): BaseViewModel<ExploreState, ExploreEvent>() {
    override val initialState: ExploreState
        get() = ExploreState()

    override fun onEvent(event: ExploreEvent) {
        when(event){
            ExploreEvent.GetAllMovies->{
                getAllMovies()
            }
          is ExploreEvent.Error->{

            }
            is ExploreEvent.GetGenres->{
                getGenres()
            }
        }
    }
    private fun getGenres()=viewModelScope.launch {
        repository.getMovieGenres().collect { genreList->
            when(genreList){
                is Resource.Loading->{
                    updateState {
                        it.copy(

                        )
                    }

                }
                is Resource.Success->{
                    updateState {
                        it.copy(
                            genre = genreList.data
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


    private fun getAllMovies()= viewModelScope.launch {
        repository.discoverAllMovies().collect {movies->
            when(movies){
                is Resource.Loading->{
                    updateState { it.copy(
                        loading = true,
                        success = false
                    ) }
                }
                is Resource.Success->{
                    updateState {
                        it.copy(
                            movies = movies.data,
                            loading = false,
                            success = true,

                        )
                    }
                }
                is Resource.Error->{
                    updateState {
                        it.copy(
                            errorMessage = movies.message,
                            success = false,
                            loading = false
                        )
                    }
                }
            }
        }
    }
    init {
onEvent(ExploreEvent.GetGenres)
    }
}