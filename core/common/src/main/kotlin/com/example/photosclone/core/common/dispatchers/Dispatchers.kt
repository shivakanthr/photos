package com.example.photosclone.core.common.dispatchers

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class Dispatcher(val dispatcher: PhotosDispatcher)

enum class PhotosDispatcher {
    Default,
    IO,
}
