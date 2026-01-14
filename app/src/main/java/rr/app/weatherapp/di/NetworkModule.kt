package rr.app.weatherapp.di

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import rr.app.weatherapp.common.Constant.BASE_URL
import rr.app.weatherapp.datasource.remote.WeatherApi
import javax.inject.Singleton


@Module()
@InstallIn(SingletonComponent::class)

object NetworkModule {

    @Provides
    @Singleton
     fun provideRetrofit(client: OkHttpClient, gson: Gson): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    @Provides
    @Singleton
     fun provideOkhttpClient (): OkHttpClient{
        val httpClient = OkHttpClient.Builder()
        val interceptor = HttpLoggingInterceptor()
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY)
        httpClient.addInterceptor(interceptor)
        return httpClient.build()
    }

    @Provides
    @Singleton
     fun provideWeatherApi(retrofit : Retrofit) : WeatherApi{
        return retrofit.create(WeatherApi::class.java
        )
    }


    @Provides
    @Singleton
     fun provideGson(): Gson {
        return GsonBuilder()
            .setLenient()
            .create()
    }

}