package rr.app.weatherapp.common.utils

import android.app.Activity
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale



fun formatUnixToTimeString(unixSeconds: Int?): String {
    val date = Date(unixSeconds?.toLong()?.times(1000) ?: 0)
    val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
    return sdf.format(date)
}


fun Long?.toTimeString(): String {
    if (this == null) return "--:--"
    val date = Date(this)
    val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
    return sdf.format(date)
}



fun ImageView.glideImage(image: Any?) = Glide.with(this).load(image).into(this)


fun Double.toCelsiusRounded(): String {
    return String.format("%.1f°C", this - 273.15)
}

fun Fragment.popBackStack() {
    findNavController().popBackStack()
}



fun Activity.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

fun Fragment.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(context, message, duration).show()
}



