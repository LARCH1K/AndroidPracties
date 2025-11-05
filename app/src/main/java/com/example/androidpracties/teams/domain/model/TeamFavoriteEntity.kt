package com.example.androidpracties.teams.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_teams")
data class TeamFavoriteEntity(
    @PrimaryKey
    val teamId: String,
    val teamName: String,
    val teamNationality: String,
    val firstAppearance: Int?,
    val constructorsChampionships: Int?,
    val driversChampionships: Int?,
    val url: String,
    val logoUrl: String
)