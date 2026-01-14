package rr.app.weatherapp.domain.repository


import rr.app.weatherapp.domain.model.Weather
import rr.app.weatherapp.domain.model.WeatherLog


interface WeatherRepository {
    suspend fun getWeather() : Result<Weather>
    suspend fun  saveWeatherLog(log: WeatherLog)
    suspend fun getWeatherHistory() : List<WeatherLog>

}