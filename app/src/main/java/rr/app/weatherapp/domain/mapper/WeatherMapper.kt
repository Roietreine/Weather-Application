package rr.app.weatherapp.domain.mapper

import rr.app.weatherapp.datasource.dto.WeatherResponseDto
import rr.app.weatherapp.domain.model.Weather


fun WeatherResponseDto.toDomain(): Weather {
    return Weather(
        cityName = name,
        countryName = sys.country,
        temperature = main.temp,
        tempFeelsLike = main.feels_like,
        tempMin =  main.temp_min,
        tempMax = main.temp_max,
        sunset = sys.sunset,
        sunrise = sys.sunrise,
        description = weather.firstOrNull()?.description,
        icon = weather.firstOrNull()?.icon
    )
}