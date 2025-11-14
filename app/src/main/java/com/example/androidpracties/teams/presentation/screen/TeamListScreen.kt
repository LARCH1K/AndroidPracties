package com.example.androidpracties.teams.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack
import com.example.androidpracties.teams.data.local.TeamsFilterDataStore
import com.example.androidpracties.teams.domain.model.TeamsFilter
import com.example.androidpracties.teams.presentation.model.TeamListViewState
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import com.example.androidpracties.teams.presentation.viewModel.TeamListViewModel
import com.example.androidpracties.uikit.FullscreenError
import com.example.androidpracties.uikit.FullscreenLoading
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.getKoin

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamListScreen(topLevelBackStack: TopLevelBackStack<Route>) {
    val viewModel = koinViewModel<TeamListViewModel>()
    val state by viewModel.viewState.collectAsStateWithLifecycle()
    val filterDataStore = getKoin().get<TeamsFilterDataStore>()
    val filter by filterDataStore.filterFlow.collectAsState(initial = TeamsFilter())
    val allNationalities = remember(state) {
        when (val curState = state.state) {
            is TeamListViewState.State.Success -> curState.data.map { it.teamNationality }
                .distinct()

            else -> emptyList()
        }
    }
    val filterBadgeCache = viewModel.filterBadgeCache
    var showFilters by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Команды F1") },
                actions = {
                    Box {
                        IconButton(onClick = { showFilters = true }) {
                            Icon(
                                imageVector = Icons.Filled.FilterList,
                                contentDescription = "Фильтр"
                            )
                            if (filterBadgeCache.shouldShowBadge) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .size(10.dp)
                                        .background(Color.Red, CircleShape)
                                )
                            }
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            if (showFilters) {
                TeamsFilterScreen(
                    initialFilter = filter,
                    nationalities = allNationalities,
                    onDone = {
                        viewModel.onApplyFilter(it)
                        showFilters = false
                    }
                )
            } else {
                TeamListScreenContent(
                    state.state,
                    viewModel::onTeamClick,
                    viewModel::onRetryClick,
                )
            }
        }
    }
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
            .clickable(
                onClick = { onTeamClick(team) },
                interactionSource = remember { MutableInteractionSource() }
            )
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