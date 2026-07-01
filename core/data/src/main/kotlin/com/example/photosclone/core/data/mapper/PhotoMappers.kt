package com.example.photosclone.core.data.mapper

import com.example.photosclone.core.database.entity.PhotoEntity
import com.example.photosclone.core.model.MediaItem
import com.example.photosclone.core.model.MediaType

fun PhotoEntity.toDomain(): MediaItem = MediaItem(
    id = id,
    mediaStoreId = mediaStoreId,
    uri = uri,
    displayName = displayName,
    mediaType = if (mediaType == MediaType.VIDEO.ordinal) MediaType.VIDEO else MediaType.IMAGE,
    dateTakenMillis = dateTakenMillis,
    dateAddedMillis = dateAddedMillis,
    width = width,
    height = height,
    sizeBytes = sizeBytes,
    durationMs = durationMs,
    isFavorite = isFavorite,
)
