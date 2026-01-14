package rr.app.weatherapp.datasource.repository

import rr.app.weatherapp.domain.repository.AuthRepository
import rr.app.weatherapp.session.SessionManager



class AuthRepositoryImpl(private val sessionManager: SessionManager) : AuthRepository {
    override fun signUp(username: String, password: String): Boolean {
        sessionManager.saveUser(username, password)
        return true
    }

    override fun login(username: String, password: String): Boolean {
        val savedUser = sessionManager.getUser()
        return if (savedUser != null && savedUser.first == username && savedUser.second == password) {
            true
        } else {
            false
        }
    }

    override fun isLoggedIn(): Boolean = sessionManager.isLoggedIn()

    override fun logout() = sessionManager.logout()
}