package rr.app.weatherapp.datasource.dto

data class WeatherResponseDto(
    val name: String,
    val main: MainDto,
    val sys: SysDto,
    val weather: List<WeatherDto>
)