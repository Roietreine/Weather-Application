package rr.app.weatherapp.datasource.repository



import rr.app.weatherapp.common.utils.config.ConfigProvider
import rr.app.weatherapp.domain.mapper.toDomain
import rr.app.weatherapp.datasource.remote.WeatherApi
import rr.app.weatherapp.domain.mapper.toEntity
import rr.app.weatherapp.domain.model.Weather
import rr.app.weatherapp.domain.model.WeatherLog
import rr.app.weatherapp.domain.repository.LocationProvider
import rr.app.weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val weatherApi: WeatherApi,
    private val locationProvider: LocationProvider,
    private val configProvider: ConfigProvider,
    private val localDataSource: WeatherLocalDataSource
) : WeatherRepository {

    override suspend fun getWeather(): Result<Weather> {
        return try {
            val location = locationProvider.getCurrentLocation()
            if (location == null) {
                return Result.failure(Exception("Unable to get location"))
            }

            val response = weatherApi.getWeather(
                lat = location.lat,
                lon = location.long,
                apiKey = configProvider.weatherApiKey
            )

            val weather = response.toDomain()

            val log = WeatherLog(
                temperature = weather.temperature,
                description = weather.description,
                city = weather.cityName,
                country = weather.countryName,
                timestamp = System.currentTimeMillis()
            )
            saveWeatherLog(log)

            Result.success(weather)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun saveWeatherLog(log: WeatherLog) {
        localDataSource.saveWeatherLog(log.toEntity())
    }

    override suspend fun getWeatherHistory(): List<WeatherLog> {
        return localDataSource.getWeatherLog().map { it.toDomain() }
    }
}