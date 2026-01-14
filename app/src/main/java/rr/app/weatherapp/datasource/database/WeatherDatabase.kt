package rr.app.weatherapp.datasource.database

import androidx.room.Database
import androidx.room.RoomDatabase
import rr.app.weatherapp.datasource.dao.WeatherDao
import rr.app.weatherapp.datasource.entity.WeatherLogEntity



@Database(
    entities = [
        WeatherLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao
}