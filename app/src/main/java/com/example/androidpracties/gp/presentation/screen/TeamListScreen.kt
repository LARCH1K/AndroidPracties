package com.example.androidpracties.gp.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.androidpracties.TeamDetails
import com.example.androidpracties.gp.presentation.MockData
import com.example.androidpracties.gp.presentation.model.TeamUiModel
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack

@Composable
fun TeamListScreen(
    topLevelBackStack: TopLevelBackStack<Route>
) {
    val teams = remember { MockData.getTeams() }

    LazyColumn {
        items(teams, key = { it.teamId }) { team ->
            TeamListItem(
                team = team,
                onTeamClick = {
                    topLevelBackStack.add(TeamDetails(team.teamId))
                }
            )
        }
    }
}

@Composable
fun TeamListItem(
    team: TeamUiModel,
    onTeamClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clickable { onTeamClick() }
            .padding(horizontal = 16.dp)
            .padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = team.teamName,
            style = MaterialTheme.typography.titleMedium,
        )

        Text(
            text = "Country: ${team.teamNationality}",
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Text(
            text = "First appearance: ${team.firstAppearance}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        if (team.constructorsChampionships != null || team.driversChampionships != null) {
            Text(
                text = "🏆 Constructors: ${team.constructorsChampionships ?: 0}, Drivers: ${team.driversChampionships ?: 0}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        HorizontalDivider()
    }
}
