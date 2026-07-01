import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

plugins {
    id("photosclone.android.library")
    id("photosclone.android.library.compose")
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

android {
    namespace = "com.example.photosclone.core.ui"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:designsystem"))
    implementation(libs.findLibrary("androidx-compose-material-icons-extended").get())

    // Coil image loading
    implementation(libs.findLibrary("coil-compose").get())
    implementation(libs.findLibrary("coil-network-okhttp").get())
    implementation(libs.findLibrary("coil-video").get())
}
