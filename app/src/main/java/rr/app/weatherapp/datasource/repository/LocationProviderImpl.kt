package rr.app.weatherapp.datasource.repository

import android.annotation.SuppressLint
import android.location.Location
import android.os.Looper
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.Priority
import kotlinx.coroutines.suspendCancellableCoroutine
import rr.app.weatherapp.domain.model.UserLocation
import rr.app.weatherapp.domain.repository.LocationProvider
import javax.inject.Inject
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class LocationProviderImpl @Inject constructor(
    private val fusedLocationProviderClient: FusedLocationProviderClient
) : LocationProvider {
    @SuppressLint("MissingPermission")
    override suspend fun getCurrentLocation(): UserLocation? =
        suspendCancellableCoroutine { cont ->

            val request = LocationRequest.Builder(
                Priority.PRIORITY_HIGH_ACCURACY,
                1_0000L
            ).setMaxUpdates(1)
                .build()

            val callback = object : LocationCallback() {
                override fun onLocationResult(result: LocationResult) {
                    val location = result.lastLocation
                    if (location != null) {
                        cont.resume(
                            UserLocation(
                                lat = location.latitude,
                                long = location.longitude
                            )
                        )
                    } else {
                        cont.resumeWithException(
                            IllegalStateException("Location unavailable")
                        )
                    }
                    fusedLocationProviderClient.removeLocationUpdates(this)
                }
            }
            fusedLocationProviderClient.requestLocationUpdates(
                request,
                callback,
                Looper.getMainLooper()
            )

            cont.invokeOnCancellation {
                fusedLocationProviderClient.removeLocationUpdates(callback)
            }
        }
}
