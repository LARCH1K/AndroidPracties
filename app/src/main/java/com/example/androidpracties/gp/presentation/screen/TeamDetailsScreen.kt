package com.example.androidpracties.gp.presentation.screen

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.androidpracties.gp.presentation.model.TeamDetailsViewState
import com.example.androidpracties.gp.presentation.model.TeamUiModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf
import com.example.androidpracties.gp.presentation.viewModel.TeamDetailsViewModel
import com.example.androidpracties.uikit.RatingBar
import androidx.core.net.toUri
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamDetailsScreen(
    team: TeamUiModel,
) {
    val viewModel = koinViewModel<TeamDetailsViewModel>(
        key = "TeamDetails_${team.teamId}"
    ) {
        parametersOf(team.teamId)
    }

    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(state.team.teamName) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.onBack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    val context = LocalContext.current
                    IconButton(onClick = {
                        shareText(context, "${state.team.teamName} - ${state.team.url}")
                    }) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                }
            )
        }
    ) { padding ->
        TeamDetailsContent(
            state = state,
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            onRatingChanged = viewModel::onRatingChanged
        )
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun TeamDetailsContent(
    state: TeamDetailsViewState,
    modifier: Modifier = Modifier,
    onRatingChanged: (Float) -> Unit = {}
) {
    val context = LocalContext.current

    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        val (headerRow, infoColumn, ratingBar) = createRefs()

        androidx.compose.foundation.layout.Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .constrainAs(headerRow) {
                    top.linkTo(parent.top, margin = 8.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    width = Dimension.fillToConstraints
                }
        ) {
            com.bumptech.glide.integration.compose.GlideImage(
                model = state.team.logoUrl,
                contentDescription = "${state.team.teamName} logo",
                contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .clip(androidx.compose.foundation.shape.RoundedCornerShape(16.dp))
            )

            Text(
                text = state.team.teamName,
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }

        Column(
            modifier = Modifier.constrainAs(infoColumn) {
                top.linkTo(headerRow.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                bottom.linkTo(ratingBar.top)
                width = Dimension.fillToConstraints
            }
        ) {
            Text("Country: ${state.team.teamNationality}", style = MaterialTheme.typography.bodyLarge)
            Text("First appearance: ${state.team.firstAppearance}", style = MaterialTheme.typography.bodyLarge)

            if (state.team.constructorsChampionships != null || state.team.driversChampionships != null) {
                Text(
                    text = "Constructors' Championships: ${state.team.constructorsChampionships ?: 0}",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = "Drivers' Championships: ${state.team.driversChampionships ?: 0}",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            val annotatedLinkString = buildAnnotatedString {
                append("More info: ")
                pushStringAnnotation(
                    tag = "URL",
                    annotation = state.team.url
                )
                withStyle(
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = MaterialTheme.colorScheme.primary
                    ).toSpanStyle()
                ) {
                    append(state.team.url)
                }
                pop()
            }

            androidx.compose.foundation.text.ClickableText(
                text = annotatedLinkString,
                onClick = { offset ->
                    annotatedLinkString
                        .getStringAnnotations(tag = "URL", start = offset, end = offset)
                        .firstOrNull()?.let { annotation ->
                            openUrl(context, annotation.item)
                        }
                }
            )
        }

        Box(
            modifier = Modifier.constrainAs(ratingBar) {
                bottom.linkTo(parent.bottom, margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            },
            contentAlignment = Alignment.Center
        ) {
            RatingBar(
                rating = state.rating,
                onRatingChanged = onRatingChanged,
                maxRating = 5
            )
        }
    }
}

fun openUrl(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
    context.startActivity(intent)
}