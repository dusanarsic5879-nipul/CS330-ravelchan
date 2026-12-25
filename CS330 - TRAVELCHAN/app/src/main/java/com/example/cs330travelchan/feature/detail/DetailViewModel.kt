package com.example.cs330travelchan.feature.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cs330travelchan.core.data.TravelRepository
import com.example.cs330travelchan.core.model.Destination
import com.example.cs330travelchan.core.model.TripNote
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel  @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private  val repository: TravelRepository
):ViewModel(){
    val destinationId: Int= savedStateHandle["destinationId"]?: 0
    val destination: StateFlow<Destination?> = repository.observeDestination(destinationId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),null)
    val notes: StateFlow<List<TripNote>> = repository.observeNotes(destinationId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun deleteDestination(onDeleted:() ->Unit){
        viewModelScope.launch {
            repository.deleteDestination(destinationId)
            onDeleted()
        }
    }
    fun addNote(month:String, title:String, content:String){
        viewModelScope.launch {
            repository.addTripNote(destinationId,month,title,content)
        }
    }
    fun updateNote(note:TripNote){
        viewModelScope.launch {
            repository.updateTripNote(note)
        }
    }
    fun deleteNote(noteId:Int){
        viewModelScope.launch {
            repository.deleteTripNote(noteId)
        }
    }
}