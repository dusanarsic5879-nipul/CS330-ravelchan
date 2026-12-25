package com.example.cs330travelchan.core.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class UserRole(val label:String){
    TRAVELER("Putnik"),
    HOST("DOMACIN/AGENCIJA")
}

//Korisnik
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id:Int=0,
    val name:String,
    val email:String,
    val role:UserRole
)

//Kategorija smestaja
@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val name: String
)

@Entity(
    tableName = "destinations",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        ),
    ForeignKey(
        entity = User::class,
        parentColumns = ["id"],
        childColumns = ["hostId"],
        onDelete = ForeignKey.CASCADE
    )
    ],
    indices = [Index("categoryId"),Index("hostId")]
)
data class  Destination(
    @PrimaryKey(autoGenerate = true) val id:Int=0,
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
//Beleska
@Entity(
    tableName = "trip_notes",
    foreignKeys = [
        ForeignKey(
            entity = Destination::class,
            parentColumns = ["id"],
            childColumns = ["destinationId"],
            onDelete = ForeignKey.CASCADE
        ),
    ForeignKey(
        entity = User::class,
        parentColumns = ["id"],
        childColumns = ["userId"],
        onDelete = ForeignKey.CASCADE
    )
    ],
    indices = [Index("destinationId"),Index("userId")]
)
data class TripNote(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val destinationId:Int,
    val userId:Int,
    val month:String,
    val title:String,
    val content: String
)
//Bookmark
@Entity(
    tableName = "bookmarks",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        ),
    ForeignKey(
        entity = Destination::class,
        parentColumns = ["id"],
        childColumns = ["destinationId"],
        onDelete = ForeignKey.CASCADE
    )
    ],
    indices = [Index("userId"),Index("destinationId")]
)
data class Bookmark(
    @PrimaryKey(autoGenerate = true)val id: Int=0,
    val userId: Int,
    val destinationId:Int
)