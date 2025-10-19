package com.example.androidpracties.teams.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack
import com.example.androidpracties.teams.presentation.model.TeamListViewState
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import com.example.androidpracties.teams.presentation.viewModel.TeamListViewModel
import com.example.androidpracties.uikit.FullscreenError
import com.example.androidpracties.uikit.FullscreenLoading
import org.koin.androidx.compose.koinViewModel


@Composable
fun TeamListScreen(topLevelBackStack: TopLevelBackStack<Route>) {
    val viewModel = koinViewModel<TeamListViewModel>()
    val state by viewModel.viewState.collectAsStateWithLifecycle()

    TeamListScreenContent(
        state.state,
        viewModel::onTeamClick,
        viewModel::onRetryClick,
    )
}

@Composable
private fun TeamListScreenContent(
    state: TeamListViewState.State,
    onTeamClick: (TeamUiModel) -> Unit = {},
    onRetryClick: () -> Unit = {}
) {
    when (state) {
        TeamListViewState.State.Loading -> FullscreenLoading()

        is TeamListViewState.State.Error -> FullscreenError(
            retry = onRetryClick,
            text = state.error
        )

        is TeamListViewState.State.Success -> LazyColumn {
            state.data.forEach { team ->
                item {
                    TeamListItem(team, onTeamClick)
                }
            }
        }
    }
}

@Composable
fun TeamListItem(
    team: TeamUiModel,
    onTeamClick: (TeamUiModel) -> Unit
) {
    Column(
        modifier = Modifier
            .clickable { onTeamClick(team) }
            .padding(horizontal = 16.dp)
            .padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = team.teamName,
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Country: ${team.teamNationality}",
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = "First appearance: ${team.firstAppearance}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (team.constructorsChampionships != null || team.driversChampionships != null) {
            Text(
                text = "🏆 Constructors: ${team.constructorsChampionships ?: 0}, Drivers: ${team.driversChampionships ?: 0}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        HorizontalDivider()
    }
}