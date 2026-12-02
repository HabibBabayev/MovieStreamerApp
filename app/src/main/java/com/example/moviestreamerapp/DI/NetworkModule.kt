package com.example.moviestreamerapp.DI

import com.example.moviestreamerapp.APIService.ApiKeyInterceptor
import com.example.moviestreamerapp.APIService.ApiService
import com.example.moviestreamerapp.general.utils.Constants.BASE_URL
import com.google.android.gms.common.api.internal.ApiKey
import com.google.api.Http
import com.google.firebase.BuildConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideHttpInterceptor(): HttpLoggingInterceptor {
val httpLoggingInterceptor= HttpLoggingInterceptor()
        //provides to manage all kind of http methods
        httpLoggingInterceptor.level = HttpLoggingInterceptor.Level.NONE

        return httpLoggingInterceptor
    }
    @Provides
    @Singleton
    fun provideApiInterceptor(): ApiKeyInterceptor{
        //gives interceptor with api key in it which helps to create http client
        return ApiKeyInterceptor()
    }

    @Provides
    @Singleton
    fun httpClient(
        httpInterceptor: HttpLoggingInterceptor,
        apiInterceptor: ApiKeyInterceptor
    ): OkHttpClient{
        return OkHttpClient.Builder().addInterceptor(apiInterceptor).addInterceptor(httpInterceptor).build()
    }




    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient
    ): Retrofit{
        val retrofit= Retrofit.Builder().baseUrl(BASE_URL).client(okHttpClient).addConverterFactory(
            GsonConverterFactory.create()
        ).build()
        return retrofit
    }
    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService{
        return retrofit.create(ApiService::class.java)
    }
}