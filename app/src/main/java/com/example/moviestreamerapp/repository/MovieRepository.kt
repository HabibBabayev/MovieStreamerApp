package com.example.moviestreamerapp.repository


import com.example.moviestreamerapp.APIService.ApiService
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.model.AdvancedMD
import com.example.moviestreamerapp.model.Genre
import com.example.moviestreamerapp.model.MovieDetails

import com.example.moviestreamerapp.model.modelOfMD.CastDetails
import com.example.moviestreamerapp.model.modelOfMD.ReviewResults
import com.example.moviestreamerapp.model.modelOfMD.Reviews
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

import javax.inject.Inject

class MovieRepository @Inject constructor(
   private val apiService: ApiService
) {
    private fun <R, T> movieApiCallUseCase(apiCall: suspend () -> retrofit2.Response<R>,emitting:(R)->T):Flow<Resource<T>> = flow{
        emit(Resource.Loading)
        try {
            val result=apiCall()
            if (result.isSuccessful){
                result.body()?.let {
                    emit(Resource.Success(emitting(it)))
                }?:emit(Resource.Error(result.message()))
            }else emit(Resource.Error(result.message()))
        } catch (e: Exception){
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)
    fun discoverAllMovies():Flow<Resource<List<MovieDetails>>> = movieApiCallUseCase({apiService.discoverMovies()}){it.movieList}
    fun getSearchedMovies(query: String):Flow<Resource<List<MovieDetails>>> = movieApiCallUseCase({apiService.getSearchedMovie(query)}){it.movieList}
    fun getPopularMovies():Flow<Resource<List<MovieDetails>>> = movieApiCallUseCase({apiService.getPopularMovies()},){it.movieList}
    fun getTopMovies():Flow<Resource<List<MovieDetails>>> = movieApiCallUseCase({apiService.getTopRatedMovies()}){it.movieList}
    fun getNewMovies():Flow<Resource<List<MovieDetails>>> = movieApiCallUseCase({apiService.getNewReleasedMovies()}){it.results}
    fun getMovieGenres():Flow<Resource<List<Genre>>> = movieApiCallUseCase({apiService.getGenres()}){it.genres}

    private fun <R, T> movieDetailApiCallCase(id:Int,apiCall: suspend (query: Int) -> retrofit2.Response<R>, emitting:(R)->T):Flow<Resource<T>> = flow{
        emit(Resource.Loading)
        try {
            val result=apiCall(id)
            if (result.isSuccessful){
                result.body()?.let {
                    emit(Resource.Success(emitting(it)))
                }?:emit(Resource.Error(result.message()))
            }else emit(Resource.Error(result.message()))
        } catch (e: Exception){
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)
    fun getSingleMovie(id: Int): Flow<Resource<AdvancedMD>> = movieDetailApiCallCase(id,{apiService.getSingleMovie(id)},{it})
    fun provideMovieCast(id: Int): Flow<Resource<List<CastDetails>>> =movieDetailApiCallCase(id,{apiService.getMovieCast(id)},{it.cast})
    fun provideMovieReviews(id: Int):Flow<Resource<Reviews>> =movieDetailApiCallCase(id,{apiService.getMovieReviews(id)},{ it  })



}