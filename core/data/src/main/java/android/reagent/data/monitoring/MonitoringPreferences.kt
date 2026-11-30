package android.reagent.data.monitoring

import android.content.Context
import android.reagent.domain.model.MonitoringState
import android.reagent.domain.model.MonitoringStatus
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.monitoringDataStore by preferencesDataStore(
    name = "monitoring_preferences"
)

@Singleton
class MonitoringPreferences @Inject constructor(
    @ApplicationContext context: Context
) {

    private val dataStore = context.monitoringDataStore

    val status: Flow<MonitoringStatus> =
        dataStore.data.map { preferences ->
            MonitoringStatus(
                state = parseState(preferences[STATE_KEY]),
                lastCheckedAt = preferences[LAST_CHECKED_AT_KEY]
            )
        }

    suspend fun updateState(
        state: MonitoringState
    ): MonitoringState {
        val preferences = dataStore.edit { preferences ->
            val previous = parseState(preferences[CONFIRMED_STATE_KEY])

            preferences[PREVIOUS_STATE_KEY] = previous.name
            preferences[STATE_KEY] = state.name
            preferences[LAST_CHECKED_AT_KEY] = System.currentTimeMillis()

            if (state.isConfirmed()) {
                preferences[CONFIRMED_STATE_KEY] = state.name
            }
        }

        return parseState(preferences[PREVIOUS_STATE_KEY])
    }

    private fun parseState(value: String?): MonitoringState =
        MonitoringState.entries.firstOrNull {
            it.name == value
        } ?: MonitoringState.UNKNOWN

    private companion object {
        val STATE_KEY = stringPreferencesKey("monitoring_state")
        val PREVIOUS_STATE_KEY = stringPreferencesKey("previous_monitoring_state")
        val CONFIRMED_STATE_KEY = stringPreferencesKey("confirmed_monitoring_state")

        val LAST_CHECKED_AT_KEY = longPreferencesKey("monitoring_last_checked_at")
    }

    private fun MonitoringState.isConfirmed(): Boolean =
        this == MonitoringState.UNRESTRICTED ||
                this == MonitoringState.WHITE_LIST_ACTIVE
}

