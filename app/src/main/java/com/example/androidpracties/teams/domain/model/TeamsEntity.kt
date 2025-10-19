package com.example.androidpracties.teams.domain.model

class TeamsEntity(
    val teamId: String,
    val teamName: String,
    val teamNationality: String,
    val firstAppearance: Int?,
    val constructorsChampionships: Int?,
    val driversChampionships: Int?,
    val url: String,
)