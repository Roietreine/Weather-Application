package rr.app.weatherapp.datasource.repository

import rr.app.weatherapp.datasource.dao.WeatherDao
import rr.app.weatherapp.datasource.entity.WeatherLogEntity
import javax.inject.Inject

class WeatherLocalDataSource @Inject constructor(
    private val weatherDao: WeatherDao
) {

    suspend fun saveWeatherLog(log: WeatherLogEntity){
        weatherDao.insertWeatherLog(log)
    }

    suspend fun getWeatherLog() : List<WeatherLogEntity>{
        return weatherDao.getWeatherLogs()
    }
}