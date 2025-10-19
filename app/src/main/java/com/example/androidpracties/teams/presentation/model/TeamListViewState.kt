package com.example.androidpracties.teams.presentation.model

data class TeamListViewState(
    val state: State = State.Loading
) {
    sealed interface State {
        object Loading : State
        data class Success(val data: List<TeamUiModel>) : State
        data class Error(val error: String) : State
    }
}