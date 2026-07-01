package com.example.photosclone.core.database.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.photosclone.core.database.entity.PhotoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PhotoDao {

    @Upsert
    suspend fun upsertAll(photos: List<PhotoEntity>)

    @Query("SELECT * FROM photos ORDER BY date_taken_millis DESC")
    fun pagingSource(): PagingSource<Int, PhotoEntity>

    @Query("SELECT * FROM photos ORDER BY date_taken_millis DESC")
    fun observeAll(): Flow<List<PhotoEntity>>

    @Query("SELECT COUNT(*) FROM photos")
    suspend fun count(): Int

    @Query("DELETE FROM photos WHERE media_store_id NOT IN (:existingMediaStoreIds)")
    suspend fun deleteMissing(existingMediaStoreIds: List<Long>)
}
