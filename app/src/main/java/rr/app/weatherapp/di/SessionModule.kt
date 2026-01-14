package rr.app.weatherapp.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import rr.app.weatherapp.datasource.repository.AuthRepositoryImpl
import rr.app.weatherapp.domain.repository.AuthRepository
import rr.app.weatherapp.session.SessionManager
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class SessionModule {


    @Provides
    @Singleton
    fun provideAuthRepository(sessionManager: SessionManager): AuthRepository {
        return AuthRepositoryImpl(sessionManager)
    }
}