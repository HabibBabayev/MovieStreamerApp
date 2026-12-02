package com.example.moviestreamerapp.DI

import com.example.moviestreamerapp.APIService.ApiKeyInterceptor
import com.example.moviestreamerapp.APIService.ApiService
import com.example.moviestreamerapp.general.utils.Constants.BASE_URL
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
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
object AppModule {

    @Provides
    @Singleton
    fun createFireBase(): FirebaseAuth{
        return FirebaseAuth.getInstance()
    }
    @Provides
    @Singleton
    fun getFireStoreDatabase(): FirebaseFirestore{
        return FirebaseFirestore.getInstance()
    }

}