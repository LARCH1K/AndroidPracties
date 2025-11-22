package com.example.androidpracties.teams.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.androidpracties.teams.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("profile_prefs")

class UserProfileDataStore(private val context: Context) {
    //val userProfileFlow: Flow<UserProfile> = context.userProfileDataStore.data

    private val dataStore = context.dataStore

    private object Keys {
        val FULL_NAME = stringPreferencesKey("profile_full_name")
        val AVATAR_URI = stringPreferencesKey("profile_avatar_uri")
        val RESUME_URL = stringPreferencesKey("profile_resume_url")
        val JOB_TITLE = stringPreferencesKey("profile_job_title")
        val FAVORITE_PAIR_TIME = stringPreferencesKey("profile_favorite_pair_time")
    }

    val profileFlow: Flow<UserProfile> = dataStore.data.map { prefs ->
        UserProfile(
            fullName = prefs[Keys.FULL_NAME] ?: "",
            avatarUri = prefs[Keys.AVATAR_URI],
            resumeUrl = prefs[Keys.RESUME_URL],
            jobTitle = prefs[Keys.JOB_TITLE],
            favoritePairTime = prefs[Keys.FAVORITE_PAIR_TIME]
        )
    }

    suspend fun saveProfile(profile: UserProfile) {
        dataStore.edit { prefs ->
            prefs[Keys.FULL_NAME] = profile.fullName
            prefs[Keys.AVATAR_URI] = profile.avatarUri.toString()
            prefs[Keys.RESUME_URL] = profile.resumeUrl.toString()
            prefs[Keys.JOB_TITLE] = profile.jobTitle ?: ""
            prefs[Keys.FAVORITE_PAIR_TIME] = profile.favoritePairTime ?: ""
        }
    }

}