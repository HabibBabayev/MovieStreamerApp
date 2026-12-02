package com.example.moviestreamerapp.APIService


import com.example.moviestreamerapp.model.GenreItem
import com.example.moviestreamerapp.model.MoviesDO
import com.example.moviestreamerapp.model.NewReleasedMoviesDO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
@GET("movie/popular")
suspend fun getPopularMovies(
    @Query("language")language: String="en-US",
    @Query("page")page:Int=1
): Response<MoviesDO>

    @GET("movie/now_playing")
    suspend fun getNewReleasedMovies(
        @Query("language")language: String="en-US",
        @Query("page")page:Int=1
    ): Response<NewReleasedMoviesDO>

    @GET("movie/top_rated")
    suspend fun getTopRatedMovies(
        @Query("language")language: String="en-US",
        @Query("page")page:Int=1
    ): Response<MoviesDO>

    @GET("genre/movie/list")
    suspend fun getGenres(
        @Query("language")language: String="en-US"
    ): Response<GenreItem>
}