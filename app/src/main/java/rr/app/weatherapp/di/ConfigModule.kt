package rr.app.weatherapp.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import rr.app.weatherapp.common.utils.config.ConfigProvider
import rr.app.weatherapp.common.utils.config.DefaultConfigProvider
import javax.inject.Singleton



@Module
@InstallIn(SingletonComponent::class)
abstract class ConfigModule {

    @Binds
    @Singleton
    abstract fun bindConfigProvider(
        impl: DefaultConfigProvider
    ): ConfigProvider
}