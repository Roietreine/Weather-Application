package rr.app.weatherapp.datasource.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "weather_logs")
data class WeatherLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val temperature : Double?,
    val city : String?,
    val country : String?,
    val description : String?,
    val timestamp: Long?
)
