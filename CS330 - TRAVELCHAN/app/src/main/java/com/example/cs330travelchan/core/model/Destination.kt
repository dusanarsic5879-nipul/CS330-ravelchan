package com.example.cs330travelchan.core.model

enum class UserRole(val label: String)
{
    TRAVELER("Putnik"),
    HOST("Domacin/Agencija")
}

//1.Entitet: Korisnik (2 aktera: Traveler i Host)
data class User(
    val id: Int,
    val name:String,
    val email:String,
    val role:UserRole
)
//2.Entintet: Kategorija smestaja
data class Category(
    val id: Int,
    val name:String
)
//3. Entitet: Destinacija
data class Destination
    (
    val id: Int,
    val categoryId:Int,
    val hostId:Int,
    val type: String,
    val title:String,
    val address: String,
    val pickPath:String,
    val price: Int,
    val bed: Int,
    val bath:Int,
    val size: Int,
    val isGarage:Boolean,
    val score: Double,
    val description: String

)
//4.Entitet: Beleska/plan puta
data class TripNote(
    val id: Int,
    val destinationId:Int,
    val userId:Int,
    val month:String,
    val title:String,
    val content: String

)

// 5 Entitet: Sacuvana destinacija
data class Bookmark(
    val id: Int,
    val userId: Int,
    val destinationId:Int
)