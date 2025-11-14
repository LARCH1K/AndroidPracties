package com.example.androidpracties.teams.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidpracties.core.launchLoadingAndError
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack
import com.example.androidpracties.teams.domain.interactor.TeamsInteractor
import com.example.androidpracties.teams.presentation.model.TeamDetailsViewState
import com.example.androidpracties.teams.presentation.model.TeamListViewState
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TeamDetailsViewModel(
    private val topLevelBackStack: TopLevelBackStack<Route>,
    private val interactor: TeamsInteractor,
    private val teamId: String
) : ViewModel() {
    private val mutableState = MutableStateFlow<TeamDetailsViewState?>(null)
    val state = mutableState.asStateFlow()

    init {
        loadDetails()
    }

    fun loadDetails() {
        viewModelScope.launchLoadingAndError(
            handleError = { e ->
                mutableState.value = TeamDetailsViewState(
                    team = TeamUiModel(
                        teamId = "",
                        teamName = "",
                        teamNationality = "",
                        firstAppearance = null,
                        constructorsChampionships = null,
                        driversChampionships = null,
                        url = "",
                        logoUrl = ""
                    ),
                    state = TeamListViewState.State.Error("Произошла какая-то ошибка. Попробуйте позже")
                )
            }
        ) {
            mutableState.value = TeamDetailsViewState(
                team = TeamUiModel(
                    teamId = "",
                    teamName = "",
                    teamNationality = "",
                    firstAppearance = null,
                    constructorsChampionships = null,
                    driversChampionships = null,
                    url = "",
                    logoUrl = ""
                ),
                state = TeamListViewState.State.Loading
            )
            val entity = interactor.getTeamDetails(teamId)
            mutableState.value = TeamDetailsViewState(
                team = TeamUiModel(
                    teamId = entity?.teamId ?: "",
                    teamName = entity?.teamName ?: "",
                    teamNationality = entity?.teamNationality ?: "",
                    firstAppearance = entity?.firstAppearance,
                    constructorsChampionships = entity?.constructorsChampionships,
                    driversChampionships = entity?.driversChampionships,
                    url = entity?.url ?: "",
                    logoUrl = ""
                ),
                state = TeamListViewState.State.Success(emptyList())
            )
        }
    }

    fun onRatingChanged(rating: Float) {
        mutableState.update { it?.copy(rating = rating) }
    }
}
