package com.example.androidpracties.teams.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.androidpracties.teams.domain.model.TeamFavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TeamFavoritesDao {
    @Query("SELECT * FROM favorite_teams")
    fun getAllFavorites(): Flow<List<TeamFavoriteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToFavorites(team: TeamFavoriteEntity)

    @Delete
    suspend fun removeFromFavorites(team: TeamFavoriteEntity)

    @Query("SELECT * FROM favorite_teams WHERE teamId = :id LIMIT 1")
    suspend fun getById(id: String): TeamFavoriteEntity?
}