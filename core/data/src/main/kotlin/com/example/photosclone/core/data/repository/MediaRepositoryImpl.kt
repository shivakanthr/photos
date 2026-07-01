package com.example.photosclone.core.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.photosclone.core.data.mapper.toDomain
import com.example.photosclone.core.database.dao.PhotoDao
import com.example.photosclone.core.model.MediaItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MediaRepositoryImpl @Inject constructor(
    private val photoDao: PhotoDao,
) : MediaRepository {

    override fun pagedMedia(): Flow<PagingData<MediaItem>> = Pager(
        config = PagingConfig(
            pageSize = PAGE_SIZE,
            prefetchDistance = PAGE_SIZE,
            enablePlaceholders = true,
        ),
        pagingSourceFactory = { photoDao.pagingSource() },
    ).flow.map { pagingData -> pagingData.map { it.toDomain() } }

    override fun observeCount(): Flow<Int> =
        photoDao.observeAll().map { it.size }

    private companion object {
        const val PAGE_SIZE = 60
    }
}
