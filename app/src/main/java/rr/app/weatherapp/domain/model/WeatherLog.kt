package rr.app.weatherapp.domain.model

data class WeatherLog(
    val temperature : Double?,
    val city : String?,
    val country : String?,
    val description : String?,
    val timestamp: Long?
)