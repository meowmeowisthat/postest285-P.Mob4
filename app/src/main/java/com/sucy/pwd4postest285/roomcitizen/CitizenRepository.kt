package com.sucy.pwd4postest285.roomcitizen


import com.sucy.pwd4postest285.roomcitizen.Citizen
import com.sucy.pwd4postest285.roomcitizen.CitizenDao
import kotlinx.coroutines.flow.Flow


class CitizenRepository(private val dao: CitizenDao) {
    val allCitizens: Flow<List<Citizen>> = dao.getAll()


    suspend fun insert(c: Citizen) = dao.insert(c)
    suspend fun deleteAll() = dao.deleteAll()
}