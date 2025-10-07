package com.example.androidpracties.gp.presentation

import com.example.androidpracties.gp.presentation.model.TeamUiModel

object MockData {
    fun getTeams(): List<TeamUiModel> = listOf(
        TeamUiModel(
            teamId = "mclaren",
            teamName = "McLaren Formula 1 Team",
            teamNationality = "Great Britain",
            firstAppearance = 1966,
            constructorsChampionships = 9,
            driversChampionships = 12,
            url = "https://en.wikipedia.org/wiki/McLaren",
            logoUrl = "https://upload.wikimedia.org/wikipedia/en/6/66/McLaren_Racing_logo.svg"
        ),
        TeamUiModel(
            teamId = "ferrari",
            teamName = "Scuderia Ferrari",
            teamNationality = "Italy",
            firstAppearance = 1950,
            constructorsChampionships = 16,
            driversChampionships = 15,
            url = "https://en.wikipedia.org/wiki/Scuderia_Ferrari",
            logoUrl = "https://i.pinimg.com/originals/5a/36/ce/5a36cef628ef0b5698f38c079f1c5cf2.jpg"
        ),
        TeamUiModel(
            teamId = "red_bull",
            teamName = "Red Bull Racing",
            teamNationality = "Austria",
            firstAppearance = 2005,
            constructorsChampionships = 6,
            driversChampionships = 8,
            url = "https://en.wikipedia.org/wiki/Red_Bull_Racing",
            logoUrl = "https://upload.wikimedia.org/wikipedia/en/6/6e/Red_Bull_Racing_logo.svg"
        ),
        TeamUiModel(
            teamId = "mercedes",
            teamName = "Mercedes Formula 1 Team",
            teamNationality = "Germany",
            firstAppearance = 1954,
            constructorsChampionships = 8,
            driversChampionships = 9,
            url = "https://en.wikipedia.org/wiki/Mercedes-Benz_in_Formula_One",
            logoUrl = "https://upload.wikimedia.org/wikipedia/en/3/34/Mercedes_AMG_Petronas_F1_Logo.svg"
        )
    )
}