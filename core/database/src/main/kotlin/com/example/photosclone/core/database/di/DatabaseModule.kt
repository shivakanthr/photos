package com.example.photosclone.core.database.di

import android.content.Context
import androidx.room.Room
import com.example.photosclone.core.database.PhotosDatabase
import com.example.photosclone.core.database.dao.PhotoDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun providePhotosDatabase(
        @ApplicationContext context: Context,
    ): PhotosDatabase = Room.databaseBuilder(
        context,
        PhotosDatabase::class.java,
        "photos.db",
    ).fallbackToDestructiveMigration(dropAllTables = true).build()

    @Provides
    fun providePhotoDao(database: PhotosDatabase): PhotoDao = database.photoDao()
}
