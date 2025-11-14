package com.example.androidpracties.teams.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidpracties.TeamDetails
import com.example.androidpracties.core.launchLoadingAndError
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack
import com.example.androidpracties.teams.data.local.TeamsFilterDataStore
import com.example.androidpracties.teams.domain.interactor.TeamsInteractor
import com.example.androidpracties.teams.domain.model.TeamsEntity
import com.example.androidpracties.teams.domain.model.TeamsFilter
import com.example.androidpracties.teams.presentation.FilterBadgeCache
import com.example.androidpracties.teams.presentation.model.TeamListViewState
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TeamListViewModel(
    private val topLevelBackStack: TopLevelBackStack<Route>,
    private val interactor: TeamsInteractor,
    private val filterDataStore: TeamsFilterDataStore,
    val filterBadgeCache: FilterBadgeCache
) : ViewModel() {

    private var fullTeamsList: List<TeamUiModel> = emptyList()


    private val mutableState = MutableStateFlow(TeamListViewState())


    val viewState = mutableState.asStateFlow()

    init {
        viewModelScope.launchLoadingAndError(
            handleError = { e -> updateState(TeamListViewState.State.Error("Ошибка")) }
        ) {
            interactor.loadTeams()
        }
        observeFiltersAndTeams()
    }

    private fun observeFiltersAndTeams() {
        viewModelScope.launch {
            combine(
                interactor.getTeamsFlow(),
                filterDataStore.filterFlow
            ) { allTeams, filter ->
                val isDefault = filter.nationality.isNullOrBlank() &&
                        filter.minConstructors == null &&
                        filter.nameQuery.isNullOrBlank()
                filterBadgeCache.shouldShowBadge = !isDefault
                fullTeamsList = mapToUi(allTeams)
                TeamListViewState.State.Success(applyFilter(fullTeamsList, filter))
            }.collect {
                updateState(it)
            }
        }
    }

    fun onApplyFilter(filter: TeamsFilter) {
        viewModelScope.launch {
            filterDataStore.updateFilter(filter)
        }
    }

    private fun applyFilter(teams: List<TeamUiModel>, filter: TeamsFilter): List<TeamUiModel> {
        return teams.filter {
            (filter.nationality.isNullOrBlank() || it.teamNationality == filter.nationality)
                    && (filter.minConstructors == null || (it.constructorsChampionships
                ?: 0) >= filter.minConstructors)
                    && (filter.nameQuery.isNullOrBlank() || it.teamName.contains(
                filter.nameQuery,
                true
            ))
        }
    }

    fun onTeamClick(team: TeamUiModel) {
        topLevelBackStack.add(TeamDetails(team.teamId))
    }

    fun onRetryClick() = loadTeams()

    private fun loadTeams() {
        viewModelScope.launchLoadingAndError(
            handleError = { e ->
                updateState(TeamListViewState.State.Error("Произошла какая-то ошибка. Попробуйте позже"))
            }
        ) {
            updateState(TeamListViewState.State.Loading)

            val teams = interactor.getTeams()
            updateState(TeamListViewState.State.Success(mapToUi(teams)))
        }
    }

    private fun updateState(state: TeamListViewState.State) =
        mutableState.update { it.copy(state = state) }

    private fun mapToUi(teams: List<TeamsEntity>): List<TeamUiModel> = teams.map { team ->
        TeamUiModel(
            teamId = team.teamId,
            teamName = team.teamName,
            teamNationality = team.teamNationality,
            firstAppearance = team.firstAppearance,
            constructorsChampionships = team.constructorsChampionships,
            driversChampionships = team.driversChampionships,
            url = team.url,
            logoUrl = ""
        )
    }
}
