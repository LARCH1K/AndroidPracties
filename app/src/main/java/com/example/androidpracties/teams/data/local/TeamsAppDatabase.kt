package com.example.androidpracties.teams.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.androidpracties.teams.domain.model.TeamFavoriteEntity

@Database(
    entities = [TeamFavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TeamsAppDatabase : RoomDatabase() {
    abstract fun favoritesDao(): TeamFavoritesDao
}