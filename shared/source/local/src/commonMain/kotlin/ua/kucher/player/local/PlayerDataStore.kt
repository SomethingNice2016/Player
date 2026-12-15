package ua.kucher.player.local

import kotlinx.coroutines.flow.Flow

interface PlayerDataStore {

    fun getColorTheme(): Flow<Int>

    suspend fun setColorTheme(color: Int)

}