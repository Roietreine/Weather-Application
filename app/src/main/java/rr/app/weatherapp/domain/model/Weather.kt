package rr.app.weatherapp.domain.model

data class Weather(
    val cityName: String?,
    val countryName : String?,
    val temperature: Double?,
    val tempFeelsLike: Double?,
    val tempMin : Double?,
    val tempMax : Double?,
    val sunrise: Int?,
    val sunset: Int?,
    val description: String?,
    val icon: String?
)