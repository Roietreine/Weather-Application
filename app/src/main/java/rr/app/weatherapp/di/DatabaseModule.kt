package rr.app.weatherapp.di

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import rr.app.weatherapp.datasource.dao.WeatherDao
import rr.app.weatherapp.datasource.database.AppDatabase
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {


    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "weather_app_db")
            .fallbackToDestructiveMigration(false)
            .build()


    @Provides
    @Singleton
    fun providesWeatherDao(db: AppDatabase): WeatherDao = db.weatherDao()

}



