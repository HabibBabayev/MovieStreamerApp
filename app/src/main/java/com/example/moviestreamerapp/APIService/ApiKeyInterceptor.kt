package com.example.moviestreamerapp.APIService

import com.example.moviestreamerapp.general.utils.Constants.API_KEY
import okhttp3.Interceptor
import okhttp3.Response


class ApiKeyInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request=chain.request()

        val url=request.url.newBuilder().addQueryParameter("api_key",API_KEY).build()
        val newRequest=request.newBuilder().url(url).build()
        return chain.proceed(newRequest)
    }
}