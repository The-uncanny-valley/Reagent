package android.reagent.domain.repository

import android.reagent.domain.model.EndpointTestResult
import android.reagent.domain.model.MonitoringStatus
import kotlinx.coroutines.flow.Flow

interface MonitoringRepository {

    suspend fun probe(url: String): EndpointTestResult

    suspend fun observeStatus(): Flow<MonitoringStatus>
}