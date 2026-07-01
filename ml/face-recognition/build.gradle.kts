import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

plugins {
    id("photosclone.android.library")
    id("photosclone.android.hilt")
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

android {
    namespace = "com.example.photosclone.ml.facerecognition"

    // Do not compress the TFLite model asset (added in Phase 3).
    androidResources {
        noCompress += listOf("tflite", "lite")
    }
}

dependencies {
    implementation(project(":core:model"))
    implementation(libs.findLibrary("kotlinx-coroutines-android").get())
    // ML Kit + TFLite dependencies are added in Phase 3.
}
