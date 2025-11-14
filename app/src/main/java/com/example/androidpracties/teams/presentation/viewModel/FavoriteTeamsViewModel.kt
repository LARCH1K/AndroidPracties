package com.example.androidpracties.teams.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidpracties.teams.data.repository.TeamFavoritesRepository
import com.example.androidpracties.teams.data.repository.toUiModel
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class FavoriteTeamsViewModel(
    private val repository: TeamFavoritesRepository
) : ViewModel() {
    private val _favorites = MutableStateFlow<List<TeamUiModel>>(emptyList())
    val favorites: StateFlow<List<TeamUiModel>> = _favorites

    init {
        viewModelScope.launch {
            repository.getFavorites()
                .map { list -> list.map { it.toUiModel() } }
                .collect { _favorites.value = it }
        }
    }

    fun removeFromFavorites(teamId: String) {
        viewModelScope.launch { repository.removeFavorite(teamId) }
    }
}