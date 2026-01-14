package rr.app.weatherapp.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import rr.app.weatherapp.datasource.repository.LocationProviderImpl
import rr.app.weatherapp.datasource.repository.WeatherRepositoryImpl
import rr.app.weatherapp.domain.repository.LocationProvider
import rr.app.weatherapp.domain.repository.WeatherRepository
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {


    @Binds
    @Singleton
    abstract fun bindLocationProvider(
        impl : LocationProviderImpl
    ) : LocationProvider

    @Binds
    @Singleton
    abstract fun bindWeatherRespositoryImpl(
        impl : WeatherRepositoryImpl
    ) : WeatherRepository

}