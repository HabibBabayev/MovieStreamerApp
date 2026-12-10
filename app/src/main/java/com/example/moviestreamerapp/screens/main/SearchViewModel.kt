package com.example.moviestreamerapp.screens.main

import com.example.moviestreamerapp.stateEventControl.SearchEvent
import com.example.moviestreamerapp.stateEventControl.SearchState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.delete
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    val apiRepository: MovieRepository
): ViewModel() {
    val textFieldState= TextFieldState()
    private val _uiState= MutableStateFlow<SearchState>(SearchState.Empty)
    val uiState: StateFlow<SearchState> get() = _uiState.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
   private val searchTextFieldState: StateFlow<SearchEvent> = snapshotFlow { textFieldState.text }
        .debounce { 1000 }
        .mapLatest { if (it.isBlank()) SearchEvent.Empty else SearchEvent.OnUserQuery(it as String) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Companion.WhileSubscribed(300),
            initialValue = SearchEvent.Empty
        )
    private suspend fun provideMovieDetails(query:String) {
        _uiState.update {
            SearchState.Searching
        }
        apiRepository.getSearchedMovies(query).collect {result->
            when(result){
                is Resource.Loading->{
                    _uiState.update {
                        delay(1000)
                        SearchState.Searching
                    }
                }
                is Resource.Success->{
                    _uiState.update {
                        val filteredProducts=result.data.filter { movieList->
                            movieList.title.orEmpty().contains(
                                query,ignoreCase = true
                            )

                        }
                        SearchState.SearchContent(query,filteredProducts)
                    }
                }
                is Resource.Error->{
                    _uiState.update {
                        SearchState.Error(result.message)
                    }

                }
            }
        }
    }
    fun getSearchDetails()=viewModelScope.launch {
            searchTextFieldState.collect {search->
                when(search){
                    is SearchEvent.Empty->{
                        _uiState.update {
                            SearchState.Empty
                        }}
                        is SearchEvent.OnUserQuery->{
                                provideMovieDetails(search.query)
                        }
                    }
                }
            }
    fun clearSearchField(){
        textFieldState.edit{
            delete(0,length)
        }
    }

    }
