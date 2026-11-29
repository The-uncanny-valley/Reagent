package android.reagent.data.di

import android.reagent.data.EndpointTestRepositoryImpl
import android.reagent.data.monitoring.MonitoringRepositoryImpl
import android.reagent.domain.repository.EndpointTestRepository
import android.reagent.domain.repository.MonitoringRepository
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
    abstract fun bindEndpointRepository(
        implementation: EndpointTestRepositoryImpl
    ): EndpointTestRepository

    @Binds
    @Singleton
    abstract fun bindMonitoringRepository(
        implementation: MonitoringRepositoryImpl
    ): MonitoringRepository
}