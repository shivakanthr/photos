package com.example.photosclone.core.model

/** Type of a media item backed by MediaStore. */
enum class MediaType {
    IMAGE,
    VIDEO,
}

/**
 * A photo or video item. Immutable and stable so Compose can skip recomposition
 * when the reference is unchanged.
 */
data class MediaItem(
    val id: Long,
    val mediaStoreId: Long,
    val uri: String,
    val displayName: String,
    val mediaType: MediaType,
    val dateTakenMillis: Long,
    val dateAddedMillis: Long,
    val width: Int,
    val height: Int,
    val sizeBytes: Long,
    val durationMs: Long = 0L,
    val isFavorite: Boolean = false,
)

/** A person formed by clustering similar faces. */
data class Person(
    val id: Long,
    val name: String?,
    val coverUri: String?,
    val faceCount: Int,
)

/** A single detected face within a photo. */
data class Face(
    val id: Long,
    val photoId: Long,
    val personId: Long?,
    val left: Int,
    val top: Int,
    val right: Int,
    val bottom: Int,
    val confidence: Float,
)

/** A free-form or auto-generated label attached to photos. */
data class Tag(
    val id: Long,
    val name: String,
)
