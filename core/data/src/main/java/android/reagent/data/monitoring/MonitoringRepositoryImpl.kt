package android.reagent.data.monitoring

import android.reagent.domain.model.EndpointTestResult
import android.reagent.domain.model.MonitoringStatus
import android.reagent.domain.repository.MonitoringRepository
import android.reagent.network.EndpointRequestExecutor
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MonitoringRepositoryImpl @Inject constructor(
    private val executor: EndpointRequestExecutor,
    private val preferences: MonitoringPreferences
) : MonitoringRepository {

    override suspend fun probe(url: String): EndpointTestResult =
        executor.execute(
            url = url,
            method = "GET",
            readBody = false
        )

    override suspend fun observeStatus(): Flow<MonitoringStatus> =
        preferences.status
}