package com.example.cs330travelchan.core.di

import android.content.Context
import androidx.room.Room
import com.example.cs330travelchan.core.data.local.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule{

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase=
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "cs330_travelchan.db"
        ).build()
    @Provides fun provideUserDao(db:AppDatabase):UserDao=db.userDao()
    @Provides fun provideCategoryDao(db:AppDatabase): CategoryDao=db.categoryDao()
    @Provides fun provideDestinationDao(db:AppDatabase):DestinationDao=db.destinationDao()
    @Provides fun provideTripNoteDao(db:AppDatabase):TripNoteDao=db.tripNoteDao()
    @Provides fun provideBookmarkDao(db:AppDatabase):BookmarkDao=db.bookmarkDao()
}