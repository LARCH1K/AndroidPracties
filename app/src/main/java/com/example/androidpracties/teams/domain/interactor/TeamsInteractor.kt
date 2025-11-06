package com.example.androidpracties.teams.domain.interactor

import com.example.androidpracties.teams.data.repository.TeamsRepository

class TeamsInteractor(
    private val repository: TeamsRepository
) {
    suspend fun getTeams() = repository.getTeams()

    suspend fun getTeamDetails(teamId: String) = repository.getTeamDetails(teamId)

    suspend fun loadTeams() = repository.loadTeams()

    fun getTeamsFlow() = repository.getTeamsFlow()
}