package rr.app.weatherapp.domain.repository

interface AuthRepository {

    fun signUp(username: String, password: String): Boolean
    fun login(username: String, password: String): Boolean

    fun isLoggedIn(): Boolean
    fun logout()
}