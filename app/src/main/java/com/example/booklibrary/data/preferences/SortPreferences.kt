package com.example.booklibrary.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.booklibrary.data.repository.SortType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "sort_preferences")

class SortPreferences(context: Context) {

    private val dataStore = context.dataStore

    val sortType: Flow<SortType> = dataStore.data.map { preferences ->
        when (preferences[SORT_TYPE_KEY]) {
            SortType.AUTHOR.name -> SortType.AUTHOR
            SortType.YEAR.name -> SortType.YEAR
            else -> SortType.TITLE
        }
    }

    suspend fun setSortType(sortType: SortType) {
        dataStore.edit { preferences ->
            preferences[SORT_TYPE_KEY] = sortType.name
        }
    }

    companion object {
        private val SORT_TYPE_KEY = stringPreferencesKey("sort_type")
    }
}
