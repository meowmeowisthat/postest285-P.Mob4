package com.sucy.pwd4postest285.roomcitizen

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.sucy.pwd4postest285.roomcitizen.AppDatabase
import com.sucy.pwd4postest285.roomcitizen.Citizen
import com.sucy.pwd4postest285.roomcitizen.CitizenRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class CitizenViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: CitizenRepository
    val citizensState: StateFlow<List<Citizen>>


    init {
        val dao = AppDatabase.getDatabase(application).citizenDao()
        repository = CitizenRepository(dao)
        citizensState = repository.allCitizens
            .map { it }
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }


    fun insert(c: Citizen) = viewModelScope.launch { repository.insert(c) }
    fun deleteAll() = viewModelScope.launch { repository.deleteAll() }
}