package rr.app.weatherapp.domain.mapper

import rr.app.weatherapp.datasource.entity.WeatherLogEntity
import rr.app.weatherapp.domain.model.WeatherLog


fun WeatherLogEntity.toDomain() = WeatherLog(
    temperature = temperature,
    city = city,
    country = country,
    description = description,
    timestamp = timestamp
)

fun WeatherLog.toEntity() = WeatherLogEntity(
    temperature = temperature,
    city = city,
    country = country,
    description = description,
    timestamp = timestamp
)