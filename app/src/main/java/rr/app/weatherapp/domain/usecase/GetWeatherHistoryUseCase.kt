package rr.app.weatherapp.domain.usecase

import rr.app.weatherapp.domain.model.WeatherLog
import rr.app.weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherHistoryUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke() : List<WeatherLog>{
        return  repository.getWeatherHistory()
    }
}