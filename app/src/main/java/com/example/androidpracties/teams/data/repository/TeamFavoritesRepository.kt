package com.example.androidpracties.teams.data.repository

import com.example.androidpracties.teams.data.local.TeamFavoritesDao
import com.example.androidpracties.teams.domain.model.TeamFavoriteEntity
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import kotlinx.coroutines.flow.Flow

class TeamFavoritesRepository(
    private val dao: TeamFavoritesDao
) {
    fun getFavorites(): Flow<List<TeamFavoriteEntity>> = dao.getAllFavorites()

    suspend fun addFavorite(team: TeamUiModel) {
        dao.addToFavorites(team.toFavoriteEntity())
    }

    suspend fun removeFavorite(teamId: String) {
        dao.getById(teamId)?.let { dao.removeFromFavorites(it) }
    }

    suspend fun isFavorite(teamId: String): Boolean = (dao.getById(teamId) != null)
}

fun TeamUiModel.toFavoriteEntity() = TeamFavoriteEntity(
    teamId, teamName, teamNationality, firstAppearance,
    constructorsChampionships, driversChampionships, url, logoUrl
)

fun TeamFavoriteEntity.toUiModel() = TeamUiModel(
    teamId, teamName, teamNationality, firstAppearance,
    constructorsChampionships, driversChampionships, url, logoUrl
)