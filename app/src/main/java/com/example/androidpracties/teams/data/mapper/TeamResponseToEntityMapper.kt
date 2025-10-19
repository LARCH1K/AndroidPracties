package com.example.androidpracties.teams.data.mapper

import com.example.androidpracties.teams.data.model.TeamResponse
import com.example.androidpracties.teams.domain.model.TeamsEntity

class TeamResponseToEntityMapper {
    fun mapTeamResponse(response: TeamResponse): TeamsEntity? {
        return response.team?.map { team ->
            TeamsEntity(
                teamId = team.teamId,
                teamName = team.teamName,
                teamNationality = team.teamNationality,
                firstAppearance = team.firstAppeareance,
                constructorsChampionships = team.constructorsChampionships,
                driversChampionships = team.driversChampionships,
                url = team.url
            )
        }?.get(0)
    }
}