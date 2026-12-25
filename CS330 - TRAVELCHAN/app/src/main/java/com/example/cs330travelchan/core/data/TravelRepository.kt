package com.example.cs330travelchan.core.data

import com.example.cs330travelchan.core.data.local.*
import com.example.cs330travelchan.core.model.*
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TravelRepository @Inject constructor(
    private val userDao:UserDao,
    private val categoryDao:CategoryDao,
    private val destinationDao:DestinationDao,
    private val tripNoteDao:TripNoteDao,
    private val bookmarkDao:BookmarkDao,
){
    fun observeCurrentUser():Flow<User?> = userDao.observerCurrentUser()
    fun observeCategories(): Flow<List<Category>> = categoryDao.observeAll()
    fun observeDestinations(): Flow<List<Destination>> =destinationDao.observeALL()
    fun observeDestination(id:Int):Flow<Destination?> = destinationDao.observeById(id)
    fun observeNotes(destinationId: Int): Flow<List<TripNote>> = tripNoteDao.observeForDestination(destinationId)
    fun observeBookmarks(userId:Int): Flow<List<Bookmark>> = bookmarkDao.observeForUser(userId)

    suspend fun getDestinationOnce(id: Int):Destination? = destinationDao.getByIdOnce(id)

    suspend fun toggleUserRole(){
        val current=userDao.getCurrentUserOnce() ?: return
        val newRole= if(current.role==UserRole.TRAVELER) UserRole.HOST else UserRole.TRAVELER
        userDao.updateUser(current.copy(role = newRole))
    }
    suspend fun addDestination(destination:Destination){
        val userId=userDao.getCurrentUserOnce()?.id ?: 1
        destinationDao.insert(destination.copy(id=0, hostId = userId))
    }
    suspend fun updateDestination(destination: Destination){
        destinationDao.update(destination)
    }
    suspend fun deleteDestination(id:Int){
        destinationDao.deleteById(id)
    }
    suspend fun addTripNote(destinationId:Int, month:String, title:String,content:String){
        val userId=userDao.getCurrentUserOnce()?.id?:1
        tripNoteDao.insert(
            TripNote(
                destinationId=destinationId,
                userId = userId,
                month = month,
                title=title,
                content = content
            )
        )
    }
    suspend fun updateTripNote(note: TripNote){
        tripNoteDao.update(note)
    }

    suspend fun deleteTripNote(noteId: Int){
        tripNoteDao.deleteById(noteId)
    }

    suspend fun  toggleBookmark(destinationId: Int){
        val userId= userDao.getCurrentUserOnce()?.id?:1
        val existing= bookmarkDao.find(userId,destinationId)
        if(existing != null){
            bookmarkDao.delete(existing)
        } else {
            bookmarkDao.insert(Bookmark(userId=userId, destinationId = destinationId))
        }
    }

    //Popunjava pocetne podatke samo pri prvom pokretanju
    suspend fun seedInitalDataIfEmpty(){
        if(userDao.getCurrentUserOnce() != null)return
        userDao.insertUser(
            User(id=1, name="Kojiro Tanne", email="Kojirotanne@yahoo.jp",role=UserRole.TRAVELER)

        )
        userDao.insertUser(
            User(id=2, name = "Agency Balkan", email="host@travelchan.rs", role=UserRole.HOST)
        )

        categoryDao.insertAll(
            listOf(
                Category(1,"Hotel"),
                Category(2,"Villa"),
                Category(3,"Tower"),
                Category(4,"Grand"),
                Category(5,"Trailer"),

            )
        )
        destinationDao.insertAll(
            listOf(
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
        )
        tripNoteDao.insertAll(
            listOf(
                TripNote(1, destinationId = 1, userId = 1, month = "July", title = "Vecera pored mora", content = "Rezervisati sto u restoranu na obali") ,
                TripNote(2, destinationId = 2, userId = 1, month = "Oktobar", title = "Obilazak Ginze", content = "Posetiti lokalne prodavnice i hramove")
            )
        )
    }
}