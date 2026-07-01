import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

plugins {
    id("photosclone.android.library")
    id("photosclone.android.hilt")
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

android {
    namespace = "com.example.photosclone.core.common"
}

dependencies {
    implementation(libs.findLibrary("kotlinx-coroutines-android").get())
}
