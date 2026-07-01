import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

plugins {
    id("photosclone.android.feature")
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

android {
    namespace = "com.example.photosclone.feature.camera"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:data"))
    implementation(project(":core:ui"))
    implementation(project(":core:designsystem"))

    implementation(libs.findLibrary("androidx-camera-core").get())
    implementation(libs.findLibrary("androidx-camera-camera2").get())
    implementation(libs.findLibrary("androidx-camera-lifecycle").get())
    implementation(libs.findLibrary("androidx-camera-view").get())
}
