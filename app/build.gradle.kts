import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

plugins {
    id("photosclone.android.application")
    id("photosclone.android.application.compose")
    id("photosclone.android.hilt")
}

// Workaround for Gradle 9.4 dropping type-safe catalog accessors in scripts that
// apply included-build convention plugins: use the programmatic VersionCatalog API.
val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

android {
    namespace = "com.example.photosclone"

    defaultConfig {
        applicationId = "com.example.photosclone"
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
}

dependencies {
    // Core modules
    implementation(project(":core:model"))
    implementation(project(":core:common"))
    implementation(project(":core:designsystem"))
    implementation(project(":core:ui"))
    implementation(project(":core:data"))

    // Feature modules
    implementation(project(":feature:gallery"))
    implementation(project(":feature:search"))
    implementation(project(":feature:people"))
    implementation(project(":feature:camera"))
    implementation(project(":feature:photo-details"))

    // Compose
    implementation(libs.findLibrary("androidx-compose-material3").get())
    implementation(libs.findLibrary("androidx-compose-material3-adaptive").get())
    implementation(libs.findLibrary("androidx-compose-ui").get())
    implementation(libs.findLibrary("androidx-compose-material-icons-extended").get())
    implementation(libs.findLibrary("androidx-activity-compose").get())
    implementation(libs.findLibrary("androidx-navigation-compose").get())

    // Lifecycle
    implementation(libs.findLibrary("androidx-core-ktx").get())
    implementation(libs.findLibrary("androidx-lifecycle-runtime-ktx").get())
    implementation(libs.findLibrary("androidx-lifecycle-runtime-compose").get())

    // WorkManager + Hilt worker factory
    implementation(libs.findLibrary("androidx-work-runtime-ktx").get())
    implementation(libs.findLibrary("androidx-hilt-work").get())
    add("ksp", libs.findLibrary("androidx-hilt-compiler").get())

    // Test
    testImplementation(libs.findLibrary("junit").get())
    androidTestImplementation(libs.findLibrary("androidx-junit").get())
    androidTestImplementation(libs.findLibrary("androidx-espresso-core").get())
    androidTestImplementation(platform(libs.findLibrary("androidx-compose-bom").get()))
    androidTestImplementation(libs.findLibrary("androidx-compose-ui-test-junit4").get())
    debugImplementation(libs.findLibrary("androidx-compose-ui-test-manifest").get())
}
