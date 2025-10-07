package com.example.androidpracties.gp.presentation.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import com.example.androidpracties.gp.presentation.MockData
import com.example.androidpracties.gp.presentation.model.TeamDetailsViewState
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack

class TeamDetailsViewModel(
    private val topLevelBackStack: TopLevelBackStack<Route>,
    private val teamId: String
) : ViewModel() {

    private val team = MockData.getTeams().first { it.teamId == teamId }

    private val mutableState = MutableStateFlow(TeamDetailsViewState(team))
    val state = mutableState.asStateFlow()

    fun onRatingChanged(rating: Float) {
        mutableState.update { it.copy(rating = rating) }
    }

    fun onFavoriteToggled() { // TODO delete
        mutableState.update { it.copy(isFavorite = !it.isFavorite) }
    }

    fun onBack() {
        topLevelBackStack.removeLast()
    }
}
