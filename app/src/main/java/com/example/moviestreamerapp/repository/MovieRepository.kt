package com.example.moviestreamerapp.repository

import android.graphics.Movie
import com.example.moviestreamerapp.APIService.ApiService
import com.example.moviestreamerapp.general.Resource
import com.example.moviestreamerapp.model.Genre
import com.example.moviestreamerapp.model.MovieDetails
import com.example.moviestreamerapp.model.MoviesDO
import com.example.moviestreamerapp.model.NewReleasedMoviesDO
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okhttp3.Response
import javax.inject.Inject

class MovieRepository @Inject constructor(
   val apiService: ApiService
) {

    private fun <R, T> movieApiCallUseCase(call: suspend () -> retrofit2.Response<R>,emitting:(R)->T):Flow<Resource<T>> = flow{
        emit(Resource.Loading)
        try {
            val result=call()
            if (result.isSuccessful){
                result.body()?.let {
                    emit(Resource.Success(emitting(it)))
                }?:emit(Resource.Error(result.message()))
            }else emit(Resource.Error(result.message()))
        } catch (e: Exception){
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)



    fun getNewReleasedMovies(): Flow<Resource<List<MovieDetails>>> = flow{
        emit(Resource.Loading)
        try {
            val result=apiService.getNewReleasedMovies()
            if (result.isSuccessful){
                result.body()?.let { response->
                    emit(Resource.Success(response.results))
                }?:emit(Resource.Error(result.message()))
            }else emit(Resource.Error(result.message()))
        } catch (e: Exception){
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun getTopRatedMovies(): Flow<Resource<List<MovieDetails>>> = flow{
        emit(Resource.Loading)
        try {
            val result=apiService.getTopRatedMovies()
            if (result.isSuccessful){
                result.body()?.let { response->
                    emit(Resource.Success(response.movieList))
                }?:emit(Resource.Error(result.message()))
            }else emit(Resource.Error(result.message()))
        } catch (e: Exception){
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)


    fun getGenres(): Flow<Resource<List<Genre>>> = flow {
        emit(Resource.Loading)
        try {
            val result=apiService.getGenres()
            if (result.isSuccessful){
                result.body()?.let { response->
                    emit(Resource.Success(response.genres))
                }?:emit(Resource.Error(result.message()))
            }else emit(Resource.Error(result.message()))
        } catch (e: Exception){
            emit(Resource.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)
}