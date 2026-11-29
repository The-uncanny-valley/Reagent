package android.reagent.domain.repository

import android.reagent.domain.model.EndpointTestResult

interface MonitoringRepository {

    suspend fun probe(url: String): EndpointTestResult
}