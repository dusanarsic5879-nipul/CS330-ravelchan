package com.example.cs330travelchan.core.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.cs330travelchan.core.model.*

@Database(
    entities=[
        User::class,
        Category::class,
        Destination::class,
        TripNote::class,
        Bookmark::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase :RoomDatabase(){
    abstract fun userDao():UserDao
    abstract  fun categoryDao():CategoryDao
    abstract  fun destinationDao():DestinationDao
    abstract  fun tripNoteDao():TripNoteDao
    abstract  fun bookmarkDao():BookmarkDao
}