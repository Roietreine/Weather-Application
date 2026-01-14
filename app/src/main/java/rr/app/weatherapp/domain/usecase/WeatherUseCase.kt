package rr.app.weatherapp.domain.usecase

import rr.app.weatherapp.domain.model.Weather
import rr.app.weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherUseCase @Inject constructor(
    private val weatherRepository: WeatherRepository
) {
    suspend operator fun invoke(): Result<Weather?> {
        return weatherRepository.getWeather()
    }
}