package com.example.moviestreamerapp.screens.main

import androidx.lifecycle.viewModelScope
import com.example.moviestreamerapp.general.BaseViewModel
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.repository.MovieRepository
import com.example.moviestreamerapp.stateEventControl.ReviewEvent
import com.example.moviestreamerapp.stateEventControl.ReviewUiState
import com.example.moviestreamerapp.stateEventControl.SingleMovieEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReviewsVM @Inject constructor(
    val repository: MovieRepository
): BaseViewModel<ReviewUiState, ReviewEvent>() {

    override val initialState: ReviewUiState
        get() = ReviewUiState()

    override fun onEvent(event: ReviewEvent) {
        when(event){
           is ReviewEvent.GetMovieReviews->{
                getMovieReview(event.id)
            }
        }
    }


    private fun getMovieReview(id: Int){
        viewModelScope.launch {
            repository.provideMovieReviews(id).collect { response->
                when(response){
                    is Resource.Loading->{
                        updateState {
                            it.copy(
                                loading = true,
                                error = false
                            )
                        }
                    }
                    is Resource.Success->{
                        updateState {
                            it.copy(
                                reviews = response.data.results,
                                totalReviews = response.data.totalResults,
                                error = false,
                                loading = false
                            )
                        }
                    }
                    is Resource.Error->{
                        updateState {
                            it.copy(
                                loading = false,
                                error = true
                            )
                        }
                    }
                }
            }
        }
    }
}