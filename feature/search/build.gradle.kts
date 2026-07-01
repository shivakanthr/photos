plugins {
    id("photosclone.android.feature")
}

android {
    namespace = "com.example.photosclone.feature.search"
}

dependencies {
    implementation(project(":core:model"))
    implementation(project(":core:data"))
    implementation(project(":core:ui"))
    implementation(project(":core:designsystem"))
}
