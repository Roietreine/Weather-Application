package rr.app.weatherapp.common.utils.config

import rr.app.weatherapp.BuildConfig
import javax.inject.Inject

class DefaultConfigProvider @Inject constructor() : ConfigProvider {
    override val weatherApiKey: String
        get() = BuildConfig.WEATHER_API_KEY

}