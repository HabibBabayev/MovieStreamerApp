package com.example.moviestreamerapp.APIService


import com.example.moviestreamerapp.model.AdvancedMD
import com.example.moviestreamerapp.model.GenreItem
import com.example.moviestreamerapp.model.MovieDetails
import com.example.moviestreamerapp.model.MoviesDO
import com.example.moviestreamerapp.model.NewReleasedMoviesDO
import com.example.moviestreamerapp.model.modelOfMD.MovieCast
import com.example.moviestreamerapp.model.modelOfMD.Reviews
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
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
    @GET("search/movie")
    suspend fun getSearchedMovie(
        @Query("query")query: String,
        @Query("include_adult")includeAdult: Boolean=false,
        @Query("language")language: String="en-US",
        @Query("page")page:Int=1
    ): Response<MoviesDO>

    @GET("discover/movie")
    suspend fun discoverMovies(
        @Query("include_adult")includeAdult: Boolean=false,
        @Query("include_video")includeVideo: Boolean=false,
        @Query("language")language: String="en-US",
        @Query("page")page:Int=1,
        @Query("sort_by")sortBy: String="popularity.desc"
    ): Response<MoviesDO>
    @GET("movie/{movie_id}")
    suspend fun getSingleMovie(
        @Path("movie_id")movieId:Int,
        @Query("language")language: String="en-US"
    ): Response<AdvancedMD>

    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCast(
        @Path("movie_id")movieId:Int,
        @Query("language")language: String="en-US"
    ): Response<MovieCast>
    @GET("movie/{movie_id}/reviews")
    suspend fun getMovieReviews(
        @Path("movie_id")movieId: Int,
        @Query("language")language: String="en-US"
    ): Response<Reviews>
}