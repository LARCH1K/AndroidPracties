package com.example.androidpracties.teams.data.repository;

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.example.androidpracties.teams.data.api.TeamsApi
import com.example.androidpracties.teams.data.mapper.TeamResponseToEntityMapper
import com.example.androidpracties.teams.data.mapper.TeamsResponseToEntityMapper

class TeamsRepository(
        private val api:TeamsApi,
        private val listMapper:TeamsResponseToEntityMapper,
        private val singleMapper: TeamResponseToEntityMapper
) {
    suspend fun getTeams() = withContext(Dispatchers.IO) {
        val response = api.getTeams()
        listMapper.mapResponse(response)
    }

    suspend fun getTeamDetails(teamId: String) = withContext(Dispatchers.IO) {
        val response = api.getTeamDetails(teamId = teamId)
        singleMapper.mapTeamResponse(response)
    }
}
