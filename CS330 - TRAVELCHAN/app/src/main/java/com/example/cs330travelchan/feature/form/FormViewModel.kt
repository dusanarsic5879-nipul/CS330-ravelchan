package com.example.cs330travelchan.feature.form

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cs330travelchan.core.data.TravelRepository
import com.example.cs330travelchan.core.model.Category
import com.example.cs330travelchan.core.model.Destination
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FormViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: TravelRepository
) : ViewModel(){

    private val rawId: Int= savedStateHandle["destinationId"] ?: -1
    val destinationId: Int? = if(rawId == -1 ) null else rawId

    val categories: StateFlow<List<Category>> = repository.observeCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    suspend fun  loadDestination(): Destination? =
        destinationId?.let { repository.getDestinationOnce(it) }

    fun saveDestination(destination: Destination, isEdit: Boolean, onDone: ()->Unit){
        viewModelScope.launch {
            if(isEdit){
                repository.updateDestination(destination)
            } else {
                repository.addDestination(destination)
            }
            onDone()
        }
    }
}