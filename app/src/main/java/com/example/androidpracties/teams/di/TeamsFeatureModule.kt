package com.example.androidpracties.teams.di

import androidx.room.Room
import com.example.androidpracties.teams.data.api.TeamsApi
import com.example.androidpracties.teams.data.local.TeamsAppDatabase
import com.example.androidpracties.teams.data.local.TeamsFilterDataStore
import com.example.androidpracties.teams.data.local.UserProfileDataStore
import com.example.androidpracties.teams.data.mapper.TeamResponseToEntityMapper
import com.example.androidpracties.teams.data.mapper.TeamsResponseToEntityMapper
import com.example.androidpracties.teams.data.repository.TeamFavoritesRepository
import com.example.androidpracties.teams.data.repository.TeamsRepository
import com.example.androidpracties.teams.domain.interactor.TeamsInteractor
import com.example.androidpracties.teams.presentation.FilterBadgeCache
import com.example.androidpracties.teams.presentation.viewModel.FavoriteTeamsViewModel
import com.example.androidpracties.teams.presentation.viewModel.TeamDetailsViewModel
import com.example.androidpracties.teams.presentation.viewModel.TeamListViewModel
import com.example.androidpracties.teams.presentation.viewModel.UserProfileViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit

val teamsFeatureModule = module {
    single { get<Retrofit>().create(TeamsApi::class.java) }

    factory { TeamsResponseToEntityMapper() }
    factory { TeamResponseToEntityMapper() }

    single { TeamsRepository(get(), get(), get()) }

    single { TeamsInteractor(get()) }

    single { TeamsFilterDataStore(get()) }

    single { FilterBadgeCache() }

    single {
        Room.databaseBuilder(get(), TeamsAppDatabase::class.java, "teams_db")
            .fallbackToDestructiveMigration()
            .build()
    }

    single { get<TeamsAppDatabase>().favoritesDao() }

    single { TeamFavoritesRepository(get()) }

    single { UserProfileDataStore(androidContext()) }

    viewModel { TeamListViewModel(get(), get(), get(), get()) }
    viewModel { (teamId: String) ->
        TeamDetailsViewModel(
            topLevelBackStack = get(),
            interactor = get(),
            teamId = teamId
        )
    }
    viewModel { FavoriteTeamsViewModel(get()) }
    viewModel { UserProfileViewModel(get()) }
}