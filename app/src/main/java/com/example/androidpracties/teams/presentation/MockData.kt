package com.example.androidpracties.teams.presentation

import com.example.androidpracties.teams.presentation.model.TeamUiModel

object MockData {
    fun getTeams(): List<TeamUiModel> = listOf(
        TeamUiModel(
            teamId = "mclaren",
            teamName = "McLaren Formula123 1 Team",
            teamNationality = "Great Britain",
            firstAppearance = 1966,
            constructorsChampionships = 9,
            driversChampionships = 12,
            url = "https://en.wikipedia.org/wiki/McLaren",
            logoUrl = "https://papik.pro/grafic/uploads/posts/2023-04/1681590842_papik-pro-p-logotip-maklaren-vektor-49.jpg"
        ),
        TeamUiModel(
            teamId = "ferrari",
            teamName = "Scuderia Ferrari",
            teamNationality = "Italy",
            firstAppearance = 1950,
            constructorsChampionships = 16,
            driversChampionships = 15,
            url = "https://en.wikipedia.org/wiki/Scuderia_Ferrari",
            logoUrl = "https://i.pinimg.com/originals/5a/3b/b6/5a3bb68c2a6cd3b1f5cbfb6b1b96df1b.jpg"
        ),
        TeamUiModel(
            teamId = "red_bull",
            teamName = "Red Bull Racing",
            teamNationality = "Austria",
            firstAppearance = 2005,
            constructorsChampionships = 6,
            driversChampionships = 8,
            url = "https://en.wikipedia.org/wiki/Red_Bull_Racing",
            logoUrl = "https://avatars.mds.yandex.net/i?id=e9d3d20acd4a26ffaa42616627ad5cee_l-8289735-images-thumbs&n=13"
        ),
        TeamUiModel(
            teamId = "mercedes",
            teamName = "Mercedes Formula 1 Team",
            teamNationality = "Germany",
            firstAppearance = 1954,
            constructorsChampionships = 8,
            driversChampionships = 9,
            url = "https://en.wikipedia.org/wiki/Mercedes-Benz_in_Formula_One",
            logoUrl = "https://avatars.mds.yandex.net/i?id=86f6aba25fe7b517ed0e9d598c566ecb_l-4011747-images-thumbs&n=13"
        ),
        TeamUiModel(
            teamId = "alpine",
            teamName = "Alpine F1 Team",
            teamNationality = "France",
            firstAppearance = 2021,
            constructorsChampionships = null,
            driversChampionships = null,
            url = "https://en.wikipedia.org/wiki/Alpine_F1_Team",
            logoUrl = "https://avatars.mds.yandex.net/i?id=b6f8ac6f1055f062f983fbfc27516d76_l-12504436-images-thumbs&n=13"
        ),
        TeamUiModel(
            teamId = "haas",
            teamName = "Haas F1 Team",
            teamNationality = "United States",
            firstAppearance = 2016,
            constructorsChampionships = null,
            driversChampionships = null,
            url = "https://en.wikipedia.org/wiki/Haas_F1_Team",
            logoUrl = "https://avatars.mds.yandex.net/i?id=b1e9e6d338e958a6bb5f1ad682be8dfa_l-5329060-images-thumbs&n=13"
        ),
        TeamUiModel(
            teamId = "rb",
            teamName = "RB F1 Team",
            teamNationality = "Italy",
            firstAppearance = 2024,
            constructorsChampionships = null,
            driversChampionships = null,
            url = "https://en.wikipedia.org/wiki/RB_Formula_One_Team",
            logoUrl = "https://cdn.sovsport.prod.plat.agency/1706098526662251292_6e50e25b43.webp?width=1000&height=720"
        ),
        TeamUiModel(
            teamId = "williams",
            teamName = "Williams Racing",
            teamNationality = "Great Britain",
            firstAppearance = 1977,
            constructorsChampionships = 9,
            driversChampionships = 7,
            url = "https://en.wikipedia.org/wiki/Williams_Grand_Prix_Engineering",
            logoUrl = "https://upload.wikimedia.org/wikipedia/commons/f/f9/Williamsracing-20200530-0001.jpg"
        ),
        TeamUiModel(
            teamId = "sauber",
            teamName = "Sauber F1 Team",
            teamNationality = "Switzerland",
            firstAppearance = 1993,
            constructorsChampionships = null,
            driversChampionships = null,
            url = "https://en.wikipedia.org/wiki/Sauber_Motorsport",
            logoUrl = "https://avatars.mds.yandex.net/i?id=b1951589128745811c87fb071e631fe7_l-4554229-images-thumbs&n=13"
        ),
        TeamUiModel(
            teamId = "aston_martin",
            teamName = "Aston Martin F1 Team",
            teamNationality = "Great Britain",
            firstAppearance = 1959,
            constructorsChampionships = null,
            driversChampionships = null,
            url = "https://en.wikipedia.org/wiki/Sauber_Motorsport",
            logoUrl = "https://avatars.mds.yandex.net/i?id=90ecac9f0d3e3f29624b6592a415d6f7_l-5277049-images-thumbs&n=13"
        )
    )
}