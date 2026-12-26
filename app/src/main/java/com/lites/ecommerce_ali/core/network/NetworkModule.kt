package com.lites.ecommerce_ali.core.network

import com.lites.ecommerce_ali.features.commerce.data.api.CommerceService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class NetworkModule {
    //interceptor will be attached to the HttpClient
    fun provideInterceptor(): HttpLoggingInterceptor
    {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY //What to log? //request + response + headers
        }
    }

    // a client will be attached to the retrofit object
    fun provideClient(): OkHttpClient
    {
        val client= OkHttpClient.Builder()
            .addInterceptor(provideInterceptor())
            .build()
        return client;
    }
    //creates a retrofit object that will call API endpoints
    fun provideRetrofit(client: OkHttpClient): Retrofit
    {
        val retrofit= Retrofit.Builder()
            .baseUrl("https://ecommerce.routemisr.com")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build();
        return retrofit;
    }
    fun provideCommerceService(retrofit: Retrofit): CommerceService
    {
        val commerceService= retrofit.create<CommerceService>();
        return commerceService;
    }
}