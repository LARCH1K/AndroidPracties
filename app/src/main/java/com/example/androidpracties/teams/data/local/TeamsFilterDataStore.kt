package com.example.androidpracties.teams.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.androidpracties.teams.domain.model.TeamsFilter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.teamsFilterDataStore by preferencesDataStore(name = "teams_filter")

class TeamsFilterDataStore(private val context: Context) {

    companion object {
        private val KEY_NATIONALITY = stringPreferencesKey("nationality")
        private val KEY_MIN_CONSTRUCTORS = intPreferencesKey("min_constructors")
        private val KEY_NAME_QUERY = stringPreferencesKey("name_query")
    }

    val filterFlow: Flow<TeamsFilter> = context.teamsFilterDataStore.data.map { prefs ->
        TeamsFilter(
            nationality = prefs[KEY_NATIONALITY],
            minConstructors = prefs[KEY_MIN_CONSTRUCTORS],
            nameQuery = prefs[KEY_NAME_QUERY]
        )
    }

    suspend fun updateFilter(filter: TeamsFilter) {
        context.teamsFilterDataStore.edit { prefs ->
            filter.nationality?.let { prefs[KEY_NATIONALITY] = it } ?: prefs.remove(KEY_NATIONALITY)
            filter.minConstructors?.let { prefs[KEY_MIN_CONSTRUCTORS] = it } ?: prefs.remove(
                KEY_MIN_CONSTRUCTORS
            )
            filter.nameQuery?.let { prefs[KEY_NAME_QUERY] = it } ?: prefs.remove(KEY_NAME_QUERY)
        }
    }
}