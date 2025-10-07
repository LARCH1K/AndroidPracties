package com.example.androidpracties.gp.presentation.model

data class TeamDetailsViewState(
    val team: TeamUiModel,
    val rating: Float = 0f,
    val isFavorite: Boolean = false
) {
    val userVoteVisible get() = rating != 0f
}
