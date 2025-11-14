package com.example.androidpracties.teams.presentation.viewModel

import android.content.Intent
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidpracties.teams.data.local.UserProfileDataStore
import com.example.androidpracties.teams.domain.model.UserProfile
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserProfileViewModel(
    private val userProfileDataStore: UserProfileDataStore
) : ViewModel() {
    val userProfile: StateFlow<UserProfile> = userProfileDataStore.profileFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, UserProfile())

    fun saveProfile(profile: UserProfile) {
        viewModelScope.launch {
            userProfileDataStore.saveProfile(profile)
        }
    }
}
