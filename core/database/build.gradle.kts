import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

plugins {
    id("photosclone.android.library")
    id("photosclone.android.room")
    id("photosclone.android.hilt")
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

android {
    namespace = "com.example.photosclone.core.database"
}

dependencies {
    implementation(project(":core:model"))
    implementation(libs.findLibrary("androidx-paging-runtime").get())
    implementation(libs.findLibrary("kotlinx-coroutines-android").get())
}
