package android.reagent.data.di

import android.reagent.data.monitoring.MonitoringSchedulerImpl
import android.reagent.domain.MonitoringScheduler
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class MonitoringModule {

    @Binds
    @Singleton
    abstract fun bindMonitoringScheduler(
        implementation: MonitoringSchedulerImpl
    ): MonitoringScheduler
}