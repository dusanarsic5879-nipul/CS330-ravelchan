package com.example.cs330travelchan.core.data.local

import androidx.room.*
import com.example.cs330travelchan.core.model.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao{
    @Query("SELECT * FROM users LIMIT 1")
    fun observerCurrentUser(): Flow<User?>

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getCurrentUserOnce(): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User):Long

    @Update
    suspend fun updateUser(user:User)
}
@Dao
interface CategoryDao{
    @Query("SELECT* FROM categories ORDER BY id ASC")
    fun observeAll():Flow<List<Category>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(categories:List<Category>)
}
@Dao
interface DestinationDao{
    @Query("SELECT * FROM destinations ORDER BY id DESC")
    fun observeALL():Flow<List<Destination>>

    @Query("SELECT * FROM destinations WHERE id= :id")
    fun observeById(id:Int):Flow<Destination?>

    @Query("SELECT* FROM destinations WHERE id = :id")
    suspend fun getByIdOnce(id:Int): Destination?

    @Insert(onConflict =OnConflictStrategy.REPLACE)
    suspend fun insert(destination: Destination):Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(destinations:List<Destination>)

    @Update
    suspend fun update(destination: Destination)

    @Query("DELETE FROM destinations WHERE id = :id")
    suspend fun deleteById(id:Int)
}
@Dao
interface TripNoteDao{
    @Query("SELECT * FROM trip_notes WHERE destinationId= :destinationId ORDER BY id DESC")
    fun observeForDestination(destinationId:Int):Flow<List<TripNote>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(note:TripNote):Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(notes:List<TripNote>)

    @Update
    suspend fun update(note:TripNote)

    @Query("DELETE FROM trip_notes WHERE id = :noteId")
    suspend fun deleteById(noteId:Int)
}
@Dao
interface BookmarkDao{
    @Query("SELECT * FROM bookmarks WHERE userId = :userId")
    fun observeForUser(userId:Int):Flow<List<Bookmark>>

    @Query("SELECT * FROM bookmarks WHERE userId = :userId AND destinationId = :destinationId LIMIT 1")
    suspend fun find(userId: Int, destinationId: Int): Bookmark?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(bookmark: Bookmark)

    @Delete
    suspend fun delete(bookmark: Bookmark)
}