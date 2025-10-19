package com.example.androidpracties.teams.di

import com.example.androidpracties.teams.data.api.TeamsApi
import com.example.androidpracties.teams.data.mapper.TeamResponseToEntityMapper
import com.example.androidpracties.teams.data.mapper.TeamsResponseToEntityMapper
import com.example.androidpracties.teams.data.repository.TeamsRepository
import com.example.androidpracties.teams.presentation.viewModel.TeamListViewModel
import com.example.androidpracties.teams.presentation.viewModel.TeamDetailsViewModel
import com.example.androidpracties.teams.domain.interactor.TeamsInteractor
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val teamsFeatureModule = module {
    single { get<Retrofit>().create(TeamsApi::class.java) }

    factory { TeamsResponseToEntityMapper() }
    factory { TeamResponseToEntityMapper() }

    single { TeamsRepository(get(), get(), get()) }

    single { TeamsInteractor(get()) }

    viewModel { TeamListViewModel(get(), get()) }
    viewModel { (teamId: String) ->
        TeamDetailsViewModel(
            topLevelBackStack = get(),
            interactor = get(),
            teamId = teamId
        )
    }
}