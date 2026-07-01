package com.example.photosclone.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.photosclone.core.database.dao.PhotoDao
import com.example.photosclone.core.database.entity.PhotoEntity

@Database(
    entities = [
        PhotoEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class PhotosDatabase : RoomDatabase() {
    abstract fun photoDao(): PhotoDao
}
