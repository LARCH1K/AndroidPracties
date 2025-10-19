package com.example.androidpracties.teams.data.api

import com.example.androidpracties.teams.data.model.TeamResponse
import com.example.androidpracties.teams.data.model.TeamsListResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface TeamsApi {
    @GET("{year}/teams")
    suspend fun getTeams(
        @Path("year") lang: String = "2024"
    ): TeamsListResponse

    @GET("{year}/teams/{teamId}")
    suspend fun getTeamDetails(
        @Path("year") year: String = "2024",
        @Path("teamId") teamId: String
    ): TeamResponse
}