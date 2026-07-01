package com.example.photosclone.core.network

/**
 * Seam for future cloud sync / backup. A concrete implementation (Retrofit/Ktor)
 * plus a Paging 3 RemoteMediator can be added later without touching the UI or
 * repository consumers.
 */
interface RemotePhotoSource {
    suspend fun isAvailable(): Boolean
}

/** Default no-op implementation used while the app is fully local/offline. */
class OfflineRemotePhotoSource : RemotePhotoSource {
    override suspend fun isAvailable(): Boolean = false
}
