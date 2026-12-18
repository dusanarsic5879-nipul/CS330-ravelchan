package com.example.cs330travelchan.core.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.cs330travelchan.core.model.*

//singelton objekat koji cuva sve podatke u memoriji CRUD
object TravelRepositoryMemory{

    //trenutno ologovani korisnik
    var currentUser by mutableStateOf(
        User(
            id= 1,
            name = "Kojiro Tanne",
            email = "Kojirotanne@yahoo.jp",
            role=UserRole.TRAVELER
        )
    )

    //predefinisane kategorije
    val categories= listOf(
        Category(1,"Hotel"),
        Category(2,"Villa"),
        Category(3,"Tower"),
        Category(4,"Grand"),
        Category(5,"Trailer")
    )

    //lista destinacija u memoriji(compose prati promene automatski)
    val destinations= mutableStateListOf(
        Destination(
            id=1, categoryId = 4,hostId=2,
            type="SLOVENIA", title="PORTOROZ",address="Grand Casino",
            pickPath = "pic_1", price = 500, bed = 2, bath = 1, size = 350,
            isGarage = false, score = 4.5, description = "Najpoznatiji slovenaciki rezort"
        ),
        Destination(
            id=2, categoryId = 1,hostId=2,
            type="JAPAN", title="TOKYO",address="Montogramy Ginza",
            pickPath = "pic_2", price = 1000, bed = 1, bath = 1, size = 500,
            isGarage = false, score = 5.0, description = "Cuveni Japanski grad"
        ),
        Destination(
            id=3, categoryId = 2,hostId=2,
            type="AMERICA", title="LOS ANGELES",address="ROYAL VILLA",
            pickPath = "pic_3", price = 999, bed = 2, bath = 1, size = 400,
            isGarage = true, score = 4.5, description = "Grad Holivuda"
        ),
        Destination(
            id=4, categoryId = 3,hostId=2,
            type="SERBIA", title="BEOGRAD",address="KULA BEOGRAD",
            pickPath = "pic_4", price = 700, bed = 3, bath = 1, size = 1100,
            isGarage = false, score = 4.3, description = "Najpoznatija destinacija na balkanu"
        )
    )

    //lista beleski vezanih za destinacije
    val tripNotes= mutableStateListOf(
        TripNote(1, destinationId = 1, userId = 1, month = "July", title = "Vecera pored mora", content = "Rezervisati sto u restoranu na obali") ,
        TripNote(2, destinationId = 2, userId = 1, month = "Oktobar", title = "Obilazak Ginze", content = "Posetiti lokalne prodavnice i hramove")
    )

    //lista sacuvanih destinacija
    val bookmarks= mutableStateListOf(
        Bookmark(1, userId = 1, destinationId = 2)
    )

    //promena aktera
    fun toggleUserRole(){
        val newRole=if(currentUser.role==UserRole.TRAVELER) UserRole.HOST else UserRole.TRAVELER
        currentUser= currentUser.copy(role = newRole)
    }

    //CRUD ZA DESTINACIJE
    fun getDestinationById(id:Int): Destination?= destinations.find { it.id==id }

    fun addDestination(destination: Destination){
        val nextId=(destinations.maxOfOrNull { it.id }?:0)+1
        destinations.add(destination.copy(id= nextId, hostId = currentUser.id))
    }
    fun updateDestination(updated:Destination){
        val index= destinations.indexOfFirst { it.id==updated.id }
        if(index!=-1){
            destinations[index]=updated
        }

    }
    fun deleteDestination(id:Int){
        destinations.removeAll{it.id==id}
        //kaskadno brisanje povezanih beleski i bookmark u memoriji
        tripNotes.removeAll{it.destinationId==id}
        bookmarks.removeAll{it.destinationId==id}
    }

    //CRUD ZA BELESKE
    fun getNotesFromDestination(destinationId:Int): List<TripNote> =
        tripNotes.filter { it.destinationId==destinationId }
    fun addTripNote(destinationId: Int, month:String, title:String, content:String){
        val nextId=(tripNotes.maxOfOrNull { it.id }?: 0)+1
        tripNotes.add(
            TripNote(
                id=nextId,
                destinationId=destinationId,
                userId = currentUser.id,
                month = month,
                title=title,
                content=content
            )
        )
    }
    fun updateTripNote(note: TripNote){
        val index= tripNotes.indexOfFirst { it.id==note.id }
        if(index!=-1){
            tripNotes[index]=note
        }
    }
    fun deleteTripNote(noteId:Int){
        tripNotes.removeAll{it.id==noteId}
    }

    //CRUD ZA BOOKMARk
    fun isBookmarked(destinationId: Int): Boolean =
        bookmarks.any{it.destinationId== destinationId && it.userId == currentUser.id}

    fun toggleBookmark(destinationId: Int){
        val existing= bookmarks.find{it.destinationId==destinationId && it.userId== currentUser.id}
        if(existing !=null){
            bookmarks.remove(existing)
        } else{
            val nextId=(bookmarks.maxOfOrNull { it.id }?:0)+1
            bookmarks.add(Bookmark(id=nextId, userId = currentUser.id,destinationId=destinationId))
        }
    }





}