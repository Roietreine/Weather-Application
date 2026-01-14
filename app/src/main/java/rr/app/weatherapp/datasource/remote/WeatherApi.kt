package rr.app.weatherapp.datasource.remote

import retrofit2.http.GET
import retrofit2.http.Query
import rr.app.weatherapp.datasource.dto.WeatherResponseDto

interface WeatherApi {

    @GET("weather")
    suspend fun getWeather(
        @Query("lat") lat: Double?,
        @Query("lon") lon: Double?,
        @Query("appid") apiKey: String
    ) : WeatherResponseDto

}