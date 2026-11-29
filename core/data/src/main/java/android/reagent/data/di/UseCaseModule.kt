package android.reagent.data.di

import android.reagent.domain.repository.MonitoringRepository
import android.reagent.domain.usecase.DetectWhitelistUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideDetectWhitelistUseCase(
        repository: MonitoringRepository
    ): DetectWhitelistUseCase =
        DetectWhitelistUseCase(repository)
}