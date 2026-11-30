package android.reagent.domain

import kotlinx.coroutines.flow.Flow

interface MonitoringScheduler {

    fun start()

    fun stop()

    fun checkNow()

    fun observeEnabled(): Flow<Boolean>

    fun observeRunning(): Flow<Boolean>
}