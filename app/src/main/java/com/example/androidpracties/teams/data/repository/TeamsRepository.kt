package com.example.androidpracties.teams.data.repository;

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.androidpracties.teams.data.api.TeamsApi
import com.example.androidpracties.teams.data.mapper.TeamResponseToEntityMapper
import com.example.androidpracties.teams.data.mapper.TeamsResponseToEntityMapper
import com.example.androidpracties.teams.domain.model.TeamsEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TeamsRepository(
        private val api:TeamsApi,
        private val listMapper:TeamsResponseToEntityMapper,
        private val singleMapper: TeamResponseToEntityMapper
) {
    private val teamsFlow = MutableStateFlow<List<TeamsEntity>>(emptyList())
    suspend fun loadTeams() {
        val response = api.getTeams()
        val teams = listMapper.mapResponse(response)
        teamsFlow.value = teams
    }

    fun getTeamsFlow(): StateFlow<List<TeamsEntity>> = teamsFlow

    suspend fun getTeams() = withContext(Dispatchers.IO) {
        val response = api.getTeams()
        listMapper.mapResponse(response)
    }

    suspend fun getTeamDetails(teamId: String) = withContext(Dispatchers.IO) {
        val response = api.getTeamDetails(teamId = teamId)
        singleMapper.mapTeamResponse(response)
    }
}
