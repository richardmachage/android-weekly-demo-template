package dev.forsythe.aimindspace.core.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dev.forsythe.aimindspace.core.security.EncryptionManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


private const val TAG = "DatastorePreferences"
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "App.DATASTORE")

class DatastorePreferences(private val context: Context) {

    companion object {
        val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")

    }


    suspend fun <T> saveValue(key: Preferences.Key<T>, value: T) {
        context.dataStore.edit { preferences ->
            preferences[key] = value
        }
    }

    suspend fun saveEncryptedValue(key: Preferences.Key<String>, value: String) {
        //encrypt the values
        val encryptedValue = EncryptionManager.encrypt(value)
        saveValue(key, encryptedValue)
    }

    fun <T> getValue(key: Preferences.Key<T>, defaultValue: T): Flow<T> {
        return context.dataStore.data.map { preferences ->
            preferences[key] ?: defaultValue
        }
    }

    fun <T> getValue(key: Preferences.Key<T>): Flow<T?> {
        return context.dataStore.data.map { preferences ->
            preferences[key] // Returns null if the key isn't set yet
        }
    }


    fun getEncryptedValue(key: Preferences.Key<String>): Flow<String?> {

        return this.getValue(key, "")
            .map { encryptedString ->
                if (encryptedString.isBlank()) return@map null
                EncryptionManager.decrypt(encryptedString)
            }
    }

    suspend fun <T> deleteValue(key: Preferences.Key<T>) {
        context.dataStore.edit { preferences ->
            preferences.remove(key)
        }
    }



    suspend fun clearAll() {
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }

}