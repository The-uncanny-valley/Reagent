package android.reagent.data.monitoring

import android.content.Context
import android.reagent.domain.model.MonitoringState
import androidx.datastore.preferences.core.edit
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

    val state: Flow<MonitoringState> =
        dataStore.data.map { preferences ->
            parseState(preferences[STATE_KEY])
        }

    suspend fun updateState(
        state: MonitoringState
    ): MonitoringState {
        val previous = dataStore.edit { preferences ->
            preferences[PREVIOUS_STATE_KEY] =
                preferences[STATE_KEY] ?: MonitoringState.UNKNOWN.name

            preferences[STATE_KEY] = state.name
        }

        return parseState(previous[PREVIOUS_STATE_KEY])
    }

    private fun parseState(value: String?): MonitoringState =
        MonitoringState.entries.firstOrNull {
            it.name == value
        } ?: MonitoringState.UNKNOWN

    private companion object {
        val STATE_KEY = stringPreferencesKey("monitoring_state")
        val PREVIOUS_STATE_KEY = stringPreferencesKey("previous_monitoring_state")
    }
}