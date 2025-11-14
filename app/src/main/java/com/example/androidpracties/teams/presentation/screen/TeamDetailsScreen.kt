package com.example.androidpracties.teams.presentation.screen

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.androidpracties.teams.data.repository.TeamFavoritesRepository
import com.example.androidpracties.teams.presentation.model.TeamDetailsViewState
import com.example.androidpracties.teams.presentation.model.TeamListViewState
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import com.example.androidpracties.teams.presentation.viewModel.TeamDetailsViewModel
import com.example.androidpracties.uikit.FullscreenLoading
import com.example.androidpracties.uikit.RatingBar
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import org.koin.compose.getKoin
import org.koin.core.parameter.parametersOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamDetailsScreen(
    teamId: String,
    teamFromFav: TeamUiModel? = null
) {
    if (teamFromFav != null) {
        TeamDetailsContent(
            state = TeamDetailsViewState(
                team = teamFromFav,
                state = TeamListViewState.State.Success(listOf(teamFromFav))
            ),
            onRatingChanged = {}
        )
    } else {
        val viewModel = koinViewModel<TeamDetailsViewModel> {
            parametersOf(teamId)
        }
        val state by viewModel.state.collectAsStateWithLifecycle()
        when (val status = state?.state) {
            TeamListViewState.State.Loading, null -> FullscreenLoading()
            is TeamListViewState.State.Error -> TeamDetailsErrorContent(
                message = status.error,
                onRetry = { viewModel.loadDetails() },
                modifier = Modifier
                    .padding(32.dp)
                    .verticalScroll(rememberScrollState())
            )

            else -> TeamDetailsContent(
                state = state!!,
                onRatingChanged = viewModel::onRatingChanged
            )
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun TeamDetailsContent(
    state: TeamDetailsViewState,
    modifier: Modifier = Modifier,
    onRatingChanged: (Float) -> Unit = {},
) {
    val context = LocalContext.current
    val repo = getKoin().get<TeamFavoritesRepository>()
    val scope = rememberCoroutineScope()

    var isFavorite by remember(state.team.teamId) { mutableStateOf(false) }
    LaunchedEffect(state.team.teamId) {
        isFavorite = repo.isFavorite(state.team.teamId)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Color.Black.copy(alpha = 0.6f),
                RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(
                    onClick = {
                        scope.launch {
                            if (isFavorite) {
                                repo.removeFavorite(state.team.teamId)
                                isFavorite = false
                            } else {
                                repo.addFavorite(state.team)
                                isFavorite = true
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Star else Icons.Outlined.Star,
                        contentDescription = if (isFavorite) "Удалить из избранного" else "Добавить в избранное",
                        tint = if (isFavorite) Color.Yellow else Color.White
                    )
                }
                IconButton(onClick = {
                    shareText(
                        context,
                        "${state.team.teamName} — ${state.team.url}"
                    )
                }) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Поделиться",
                        tint = Color.White
                    )
                }
            }
            GlideImage(
                model = state.team.logoUrl,
                contentDescription = state.team.teamName,
                modifier = Modifier
                    .fillMaxWidth()
                    .size(200.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Fit
            )
            Text(
                text = "Name: ${state.team.teamName}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
            Text(
                text = "Country: ${state.team.teamNationality}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
            Text(
                text = "First appearance: ${state.team.firstAppearance}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
            Text(
                text = "Constructors' Championships: ${state.team.constructorsChampionships}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
            Text(
                text = "Drivers' Championships: ${state.team.driversChampionships}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
            ClickableText(
                text = AnnotatedString(state.team.url),
                style = MaterialTheme.typography.labelMedium.copy(
                    color = MaterialTheme.colorScheme.primary
                )
            ) {
                openUrl(context, state.team.url)
            }
            RatingBar(
                rating = state.rating,
                onRatingChanged = onRatingChanged,
            )
            if (state.userVoteVisible) {
                Text(
                    "Ваш рейтинг: ${state.rating}",
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun TeamDetailsErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Color.Black.copy(alpha = 0.6f),
                RoundedCornerShape(20.dp)
            )
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = message,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
            androidx.compose.material3.Button(onClick = onRetry) {
                Text("Повторить", color = Color.White)
            }
        }
    }
}

fun openUrl(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
    context.startActivity(intent)
}