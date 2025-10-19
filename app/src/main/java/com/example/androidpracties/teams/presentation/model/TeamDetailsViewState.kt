package com.example.androidpracties.teams.presentation.model

import com.example.androidpracties.teams.presentation.model.TeamListViewState.State

data class TeamDetailsViewState(
    val team: TeamUiModel,
    val state: State = State.Loading,
    val rating: Float = 0f
) {
    val userVoteVisible get() = rating != 0f
}
