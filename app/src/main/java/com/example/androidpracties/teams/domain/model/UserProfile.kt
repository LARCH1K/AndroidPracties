package com.example.androidpracties.teams.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class UserProfile(
    val fullName: String = "",
    val avatarUri: String? = "",
    val resumeUrl: String? = "",
    val jobTitle: String? = "",
    val favoritePairTime: String? = null
)