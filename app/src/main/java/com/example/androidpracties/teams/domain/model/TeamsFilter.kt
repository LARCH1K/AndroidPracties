package com.example.androidpracties.teams.domain.model

data class TeamsFilter(
    val nationality: String? = null,
    val minConstructors: Int? = null,
    val nameQuery: String? = null,
)