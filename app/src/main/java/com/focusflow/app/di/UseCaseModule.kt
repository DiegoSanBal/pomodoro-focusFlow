package com.focusflow.app.di

import com.focusflow.app.domain.repository.SettingsRepository
import com.focusflow.app.domain.repository.TimerRepository
import com.focusflow.app.domain.usecase.GetStatisticsUseCase
import com.focusflow.app.domain.usecase.SaveSessionUseCase
import com.focusflow.app.domain.usecase.TimerUseCases
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideTimerUseCases(
        timerRepository: TimerRepository,
        settingsRepository: SettingsRepository
    ): TimerUseCases {
        return TimerUseCases(timerRepository, settingsRepository)
    }

    @Provides
    @Singleton
    fun provideGetStatisticsUseCase(
        timerRepository: TimerRepository
    ): GetStatisticsUseCase {
        return GetStatisticsUseCase(timerRepository)
    }

    @Provides
    @Singleton
    fun provideSaveSessionUseCase(
        timerRepository: TimerRepository
    ): SaveSessionUseCase {
        return SaveSessionUseCase(timerRepository)
    }
}
