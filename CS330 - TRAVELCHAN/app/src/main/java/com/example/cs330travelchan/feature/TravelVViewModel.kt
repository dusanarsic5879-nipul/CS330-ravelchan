package com.example.cs330travelchan.feature

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cs330travelchan.core.data.TravelRepository
import com.example.cs330travelchan.core.model.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.lang.Thread.State
import javax.inject.Inject

@HiltViewModel
class TravelVViewModel @Inject constructor(
    private val repository: TravelRepository
) : ViewModel(){
    val currentUser: StateFlow<User?> = repository.observeCurrentUser()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),null)
    val categories: StateFlow<List<Category>> = repository.observeCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val destinations: StateFlow<List<Destination>> = repository.observeDestinations()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val bookmarkedIds: StateFlow<Set<Int>> = repository.observeBookmarks(1)
        .map { list->list.map{it.destinationId}.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    fun toggleBookmark(destinationId: Int){
        viewModelScope.launch { repository.toggleBookmark(destinationId) }
    }
    fun toggleUserRole(){
        viewModelScope.launch { repository.toggleUserRole() }
    }

}