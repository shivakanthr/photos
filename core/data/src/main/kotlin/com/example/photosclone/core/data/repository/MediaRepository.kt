package com.example.photosclone.core.data.repository

import androidx.paging.PagingData
import com.example.photosclone.core.model.MediaItem
import kotlinx.coroutines.flow.Flow

/**
 * Single source of truth for photos/videos. Backed by Room today; a cloud
 * RemoteMediator can be layered in later without changing this contract.
 */
interface MediaRepository {
    fun pagedMedia(): Flow<PagingData<MediaItem>>
    fun observeCount(): Flow<Int>
}
