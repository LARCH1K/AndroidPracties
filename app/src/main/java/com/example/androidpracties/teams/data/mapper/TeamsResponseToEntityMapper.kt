package com.example.androidpracties.teams.data.mapper;

import com.example.androidpracties.teams.data.model.TeamsListResponse;
import com.example.androidpracties.teams.domain.model.TeamsEntity;

class TeamsResponseToEntityMapper {
    fun mapResponse(response: TeamsListResponse): List<TeamsEntity> {
        return response.teams?.map { team ->
            TeamsEntity(
                teamId = team.teamId,
                teamName = team.teamName,
                teamNationality = team.teamNationality,
                firstAppearance = team.firstAppeareance,
                constructorsChampionships = team.constructorsChampionships,
                driversChampionships = team.driversChampionships,
                url = team.url
            )
        }.orEmpty()
    }
}
