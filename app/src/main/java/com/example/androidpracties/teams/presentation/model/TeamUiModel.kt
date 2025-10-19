package com.example.androidpracties.teams.presentation.model

import kotlinx.serialization.Serializable

@Serializable
data class TeamUiModel(
    val teamId: String,
    val teamName: String,
    val teamNationality: String,
    val firstAppearance: Int?,
    val constructorsChampionships: Int?,
    val driversChampionships: Int?,
    val url: String,
    val logoUrl: String
)
