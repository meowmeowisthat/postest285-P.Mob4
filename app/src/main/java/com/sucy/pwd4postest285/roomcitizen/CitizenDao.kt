package com.sucy.pwd4postest285.roomcitizen


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.sucy.pwd4postest285.roomcitizen.Citizen
import kotlinx.coroutines.flow.Flow


@Dao
interface CitizenDao {
    @Insert
    suspend fun insert(citizen: Citizen)


    @Query("SELECT * FROM citizens ORDER BY id ASC")
    fun getAll(): Flow<List<Citizen>>


    @Query("DELETE FROM citizens")
    suspend fun deleteAll()
}