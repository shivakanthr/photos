package com.example.photosclone.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Photo/video record mirrored from MediaStore. Additional entities (Person, Face, Tag,
 * cross-refs, FTS) are added in Phase 1.
 */
@Entity(
    tableName = "photos",
    indices = [
        Index(value = ["media_store_id"], unique = true),
        Index(value = ["date_taken_millis"]),
        Index(value = ["media_type"]),
        Index(value = ["is_favorite"]),
        Index(value = ["faces_processed"]),
    ],
)
data class PhotoEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    @ColumnInfo(name = "media_store_id")
    val mediaStoreId: Long,
    @ColumnInfo(name = "uri")
    val uri: String,
    @ColumnInfo(name = "display_name")
    val displayName: String,
    @ColumnInfo(name = "media_type")
    val mediaType: Int,
    @ColumnInfo(name = "date_taken_millis")
    val dateTakenMillis: Long,
    @ColumnInfo(name = "date_added_millis")
    val dateAddedMillis: Long,
    @ColumnInfo(name = "width")
    val width: Int,
    @ColumnInfo(name = "height")
    val height: Int,
    @ColumnInfo(name = "size_bytes")
    val sizeBytes: Long,
    @ColumnInfo(name = "duration_ms")
    val durationMs: Long = 0L,
    @ColumnInfo(name = "is_favorite")
    val isFavorite: Boolean = false,
    @ColumnInfo(name = "faces_processed")
    val facesProcessed: Boolean = false,
)
