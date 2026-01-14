package rr.app.weatherapp.datasource.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import rr.app.weatherapp.datasource.entity.WeatherLogEntity


@Dao
interface WeatherDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeatherLog(log: WeatherLogEntity)


    @Query("SELECT * FROM weather_logs ORDER BY timestamp DESC")
    suspend fun getWeatherLogs(): List<WeatherLogEntity>


}