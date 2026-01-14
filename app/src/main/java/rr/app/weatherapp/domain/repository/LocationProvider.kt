package rr.app.weatherapp.domain.repository

import android.location.Location
import rr.app.weatherapp.domain.model.UserLocation

interface LocationProvider {
    suspend fun getCurrentLocation() : UserLocation?
}