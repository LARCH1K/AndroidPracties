package com.example.androidpracties.teams.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.SmallTopAppBar
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.androidpracties.TeamDetails
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import com.example.androidpracties.teams.presentation.viewModel.FavoriteTeamsViewModel
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteTeamsScreen(topLevelBackStack: TopLevelBackStack<Route>) {
    val viewModel = koinViewModel<FavoriteTeamsViewModel>()
    val favorites by viewModel.favorites.collectAsState()

    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = { Text("Избранные команды") }
            )
        }
    ) { padding ->
        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Нет избранных команд",
                    color = Color.Gray,
                    style = MaterialTheme.typography.titleLarge
                )
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(favorites) { team ->
                    FavoriteTeamListItem(
                        team = team,
                        onTeamClick = { clickedTeam ->
                            topLevelBackStack.add(TeamDetails(clickedTeam.teamId, clickedTeam))
                        },
                        onRemoveFromFavorite = { viewModel.removeFromFavorites(team.teamId) }
                    )
                }
            }
        }
    }
}

@Composable
fun FavoriteTeamListItem(
    team: TeamUiModel,
    onTeamClick: (TeamUiModel) -> Unit,
    onRemoveFromFavorite: () -> Unit
) {
    Column(
        modifier = Modifier
            .clickable(
                onClick = { onTeamClick(team) },
                indication = rememberRipple(),
                interactionSource = remember { MutableInteractionSource() }
            )
            .padding(horizontal = 16.dp)
            .padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = team.teamName,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onRemoveFromFavorite) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "Удалить из избранного",
                    tint = Color.Yellow
                )
            }
        }
        Text(
            text = "Country: ${team.teamNationality}",
            style = MaterialTheme.typography.bodyMedium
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