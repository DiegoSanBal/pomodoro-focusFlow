package com.focusflow.app.di

import com.focusflow.app.data.repository.SettingsRepositoryImpl
import com.focusflow.app.data.repository.TimerRepositoryImpl
import com.focusflow.app.domain.repository.SettingsRepository
import com.focusflow.app.domain.repository.TimerRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTimerRepository(
        impl: TimerRepositoryImpl
    ): TimerRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        impl: SettingsRepositoryImpl
    ): SettingsRepository
}
