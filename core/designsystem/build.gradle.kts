import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

plugins {
    id("photosclone.android.library")
    id("photosclone.android.library.compose")
}

val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

android {
    namespace = "com.example.photosclone.core.designsystem"
}

dependencies {
    implementation(libs.findLibrary("androidx-compose-material-icons-extended").get())
}
