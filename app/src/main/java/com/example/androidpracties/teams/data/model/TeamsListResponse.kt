package com.example.androidpracties.teams.data.model

import androidx.annotation.Keep
import kotlinx.serialization.Serializable

@Keep
@Serializable
class TeamsListResponse(
    val api: String,
    val url: String,
    val limit: Int,
    val offset: Int,
    val total: Int,
    val season: Int,
    val championshipId: String,
    val teams: List<TeamDto>?
)

@Keep
@Serializable
class TeamResponse(
    val api: String,
    val url: String,
    val total: Int,
    val season: Int,
    val team: List<TeamDto>?
)

@Keep
@Serializable
class TeamDto(
    val teamId: String,
    val teamName: String,
    val teamNationality: String,
    val firstAppeareance: Int?,
    val constructorsChampionships: Int?,
    val driversChampionships: Int?,
    val url: String,
)
